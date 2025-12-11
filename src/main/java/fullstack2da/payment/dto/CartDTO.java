package fullstack2da.payment.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CartDTO {
  private Long id;
  private String userId;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private List<CartItemDTO> items;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getUserId() { return userId; }
  public void setUserId(String userId) { this.userId = userId; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public LocalDateTime getUpdatedAt() { return updatedAt; }
  public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
  public List<CartItemDTO> getItems() { return items; }
  public void setItems(List<CartItemDTO> items) { this.items = items; }
}
