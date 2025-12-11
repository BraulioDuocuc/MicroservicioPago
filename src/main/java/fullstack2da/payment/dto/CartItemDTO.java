package fullstack2da.payment.dto;

public class CartItemDTO {
  private Long id;
  private Long obraId;
  private Integer quantity;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getObraId() { return obraId; }
  public void setObraId(Long obraId) { this.obraId = obraId; }
  public Integer getQuantity() { return quantity; }
  public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
