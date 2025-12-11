package fullstack2da.payment.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import fullstack2da.payment.dto.CartDTO;
import fullstack2da.payment.dto.CartItemDTO;
import fullstack2da.payment.dto.ObraDTO;
import fullstack2da.payment.model.Order;
import fullstack2da.payment.model.OrderItem;
import fullstack2da.payment.repository.OrderRepository;

@Service
@Transactional
public class OrderService {
  private final OrderRepository orders;
  private final RestTemplate http = new RestTemplate();
  private final String obrasBaseUrl = "http://localhost:8081/api/v1/obras";

  public OrderService(OrderRepository orders) {
    this.orders = orders;
  }

  public Order createFromCart(CartDTO cart) {
    Order order = new Order();
    order.setUserId(cart.getUserId());
    order.setCreatedAt(LocalDateTime.now());
    int total = 0;
    for (CartItemDTO it : cart.getItems()) {
      ObraDTO obra = http.getForObject(obrasBaseUrl + "/" + it.getObraId(), ObraDTO.class);
      int unit = obra == null || obra.getPrecio() == null ? 0 : obra.getPrecio();
      int line = unit * (it.getQuantity() == null ? 0 : it.getQuantity());
      OrderItem oi = new OrderItem();
      oi.setOrder(order);
      oi.setObraId(it.getObraId());
      oi.setQuantity(it.getQuantity());
      oi.setUnitPrice(unit);
      oi.setLineTotal(line);
      order.getItems().add(oi);
      total += line;
    }
    order.setTotal(total);
    return orders.save(order);
  }

  public Order create(String userId, java.util.List<CartItemDTO> items) {
    Order order = new Order();
    order.setUserId(userId);
    order.setCreatedAt(LocalDateTime.now());
    int total = 0;
    for (CartItemDTO it : items) {
      ObraDTO obra = http.getForObject(obrasBaseUrl + "/" + it.getObraId(), ObraDTO.class);
      int unit = obra == null || obra.getPrecio() == null ? 0 : obra.getPrecio();
      int line = unit * (it.getQuantity() == null ? 0 : it.getQuantity());
      OrderItem oi = new OrderItem();
      oi.setOrder(order);
      oi.setObraId(it.getObraId());
      oi.setQuantity(it.getQuantity());
      oi.setUnitPrice(unit);
      oi.setLineTotal(line);
      order.getItems().add(oi);
      total += line;
    }
    order.setTotal(total);
    return orders.save(order);
  }

  public Order get(Long id) {
    return orders.findById(id).orElseThrow(() -> new RuntimeException("not_found"));
  }
}
