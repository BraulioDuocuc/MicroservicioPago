package fullstack2da.payment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "order_id")
  private Order order;

  private Long obraId;
  private Integer quantity;
  private Integer unitPrice;
  private Integer lineTotal;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Order getOrder() { return order; }
  public void setOrder(Order order) { this.order = order; }
  public Long getObraId() { return obraId; }
  public void setObraId(Long obraId) { this.obraId = obraId; }
  public Integer getQuantity() { return quantity; }
  public void setQuantity(Integer quantity) { this.quantity = quantity; }
  public Integer getUnitPrice() { return unitPrice; }
  public void setUnitPrice(Integer unitPrice) { this.unitPrice = unitPrice; }
  public Integer getLineTotal() { return lineTotal; }
  public void setLineTotal(Integer lineTotal) { this.lineTotal = lineTotal; }
}
