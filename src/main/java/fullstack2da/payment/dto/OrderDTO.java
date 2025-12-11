package fullstack2da.payment.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDTO {
  private Long id;
  private String userId;
  private Integer total;
  private LocalDateTime createdAt;
  private List<OrderItemDTO> items;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getUserId() { return userId; }
  public void setUserId(String userId) { this.userId = userId; }
  public Integer getTotal() { return total; }
  public void setTotal(Integer total) { this.total = total; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public List<OrderItemDTO> getItems() { return items; }
  public void setItems(List<OrderItemDTO> items) { this.items = items; }
}
