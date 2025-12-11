package fullstack2da.payment.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fullstack2da.payment.dto.ObraDTO;
import fullstack2da.payment.dto.OrderDTO;
import fullstack2da.payment.dto.OrderItemDTO;
import fullstack2da.payment.model.Order;
import fullstack2da.payment.repository.OrderRepository;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/v1/payments/orders")
@org.springframework.web.bind.annotation.CrossOrigin(origins = "http://localhost:5173")
public class OrderController {
  private final OrderRepository orders;
  private final RestTemplate http = new RestTemplate();
  private final String obrasBaseUrl = "http://localhost:8081/api/v1/obras";

  public OrderController(OrderRepository orders) {
    this.orders = orders;
  }

  @GetMapping("/{id}")
  public ResponseEntity<OrderDTO> get(@PathVariable("id") Long id) {
    return orders.findById(id)
      .map(o -> {
        OrderDTO dto = new OrderDTO();
        dto.setId(o.getId());
        dto.setUserId(o.getUserId());
        dto.setTotal(o.getTotal());
        dto.setCreatedAt(o.getCreatedAt());
        dto.setItems(o.getItems().stream().map(oi -> {
          OrderItemDTO iidto = new OrderItemDTO();
          iidto.setObraId(oi.getObraId());
          iidto.setQuantity(oi.getQuantity());
          iidto.setUnitPrice(oi.getUnitPrice());
          iidto.setLineTotal(oi.getLineTotal());
          try {
            ObraDTO obra = http.getForObject(obrasBaseUrl + "/" + oi.getObraId(), ObraDTO.class);
            if (obra != null) iidto.setTitulo(obra.getTitulo());
          } catch (Exception e) {}
          return iidto;
        }).collect(Collectors.toList()));
        return ResponseEntity.ok(dto);
      })
      .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @GetMapping
  public ResponseEntity<List<OrderDTO>> listByUser(@RequestParam(name = "userId") String userId) {
    List<Order> list = orders.findByUserId(userId);
    List<OrderDTO> dtos = list.stream().map(o -> {
      OrderDTO dto = new OrderDTO();
      dto.setId(o.getId());
      dto.setUserId(o.getUserId());
      dto.setTotal(o.getTotal());
      dto.setCreatedAt(o.getCreatedAt());
      dto.setItems(o.getItems().stream().map(oi -> {
        OrderItemDTO iidto = new OrderItemDTO();
        iidto.setObraId(oi.getObraId());
        iidto.setQuantity(oi.getQuantity());
        iidto.setUnitPrice(oi.getUnitPrice());
        iidto.setLineTotal(oi.getLineTotal());
        try {
          ObraDTO obra = http.getForObject(obrasBaseUrl + "/" + oi.getObraId(), ObraDTO.class);
          if (obra != null) iidto.setTitulo(obra.getTitulo());
        } catch (Exception e) {}
        return iidto;
      }).collect(Collectors.toList()));
      return dto;
    }).collect(Collectors.toList());
    return ResponseEntity.ok(dtos);
  }
}
