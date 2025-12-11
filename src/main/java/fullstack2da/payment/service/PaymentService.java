package fullstack2da.payment.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import fullstack2da.payment.dto.CartDTO;
import fullstack2da.payment.dto.PaymentResponse;
import fullstack2da.payment.model.Order;

@Service
public class PaymentService {
  private final RestTemplate http = new RestTemplate();
  private final String cartBaseUrl = "http://localhost:8082/api/v1/cart";
  private final OrderService orders;

  public PaymentService(OrderService orders) {
    this.orders = orders;
  }

  public PaymentResponse checkout(Long cartId, String authHeader) {
    try {
      org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
      if (authHeader != null) headers.set("Authorization", authHeader);
      org.springframework.http.HttpEntity<Void> entity = new org.springframework.http.HttpEntity<>(null, headers);
      org.springframework.http.ResponseEntity<java.util.Map<String, Object>> getResp = http.exchange(
        cartBaseUrl + "/" + cartId,
        org.springframework.http.HttpMethod.GET,
        entity,
        new org.springframework.core.ParameterizedTypeReference<java.util.Map<String, Object>>() {}
      );
      java.util.Map<String, Object> map = getResp.getBody();
      if (map == null || !map.containsKey("items")) {
        throw new RuntimeException("cart_empty");
      }
      String userId = String.valueOf(map.get("userId"));
      java.util.List<?> rawItems = (java.util.List<?>) map.get("items");
      java.util.List<fullstack2da.payment.dto.CartItemDTO> built = new java.util.ArrayList<>();
      for (Object o : rawItems) {
        if (o instanceof java.util.Map<?,?> ri) {
          Object obraId = ri.get("obraId");
          Object quantity = ri.get("quantity");
          fullstack2da.payment.dto.CartItemDTO dto = new fullstack2da.payment.dto.CartItemDTO();
          if (obraId != null) dto.setObraId(Long.valueOf(String.valueOf(obraId)));
          if (quantity != null) dto.setQuantity(Integer.valueOf(String.valueOf(quantity)));
          built.add(dto);
        }
      }
      Order order = orders.create(userId, built);
      org.springframework.http.ResponseEntity<CartDTO> resp = http.exchange(cartBaseUrl + "/" + cartId + "/checkout", org.springframework.http.HttpMethod.POST, entity, CartDTO.class);
      if (!resp.getStatusCode().is2xxSuccessful() || resp.getBody() == null) {
        throw new RuntimeException("checkout_failed");
      }
      return new PaymentResponse("success", cartId, resp.getBody(), order.getId(), order.getTotal());
    } catch (RestClientException e) {
      throw new RuntimeException("cart_unavailable");
    }
  }
}
