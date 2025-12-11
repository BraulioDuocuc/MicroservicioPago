package fullstack2da.payment.dto;

public class OrderItemDTO {
  private Long obraId;
  private String titulo;
  private Integer quantity;
  private Integer unitPrice;
  private Integer lineTotal;

  public Long getObraId() { return obraId; }
  public void setObraId(Long obraId) { this.obraId = obraId; }
  public String getTitulo() { return titulo; }
  public void setTitulo(String titulo) { this.titulo = titulo; }
  public Integer getQuantity() { return quantity; }
  public void setQuantity(Integer quantity) { this.quantity = quantity; }
  public Integer getUnitPrice() { return unitPrice; }
  public void setUnitPrice(Integer unitPrice) { this.unitPrice = unitPrice; }
  public Integer getLineTotal() { return lineTotal; }
  public void setLineTotal(Integer lineTotal) { this.lineTotal = lineTotal; }
}
