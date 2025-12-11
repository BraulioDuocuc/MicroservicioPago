package fullstack2da.payment.dto;

public class PaymentResponse {
  private String status;
  private Long cartId;
  private CartDTO cart;
  private Long orderId;
  private Integer total;

  public PaymentResponse() {}
  public PaymentResponse(String status, Long cartId, CartDTO cart, Long orderId, Integer total) {
    this.status = status;
    this.cartId = cartId;
    this.cart = cart;
    this.orderId = orderId;
    this.total = total;
  }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
  public Long getCartId() { return cartId; }
  public void setCartId(Long cartId) { this.cartId = cartId; }
  public CartDTO getCart() { return cart; }
  public void setCart(CartDTO cart) { this.cart = cart; }
  public Long getOrderId() { return orderId; }
  public void setOrderId(Long orderId) { this.orderId = orderId; }
  public Integer getTotal() { return total; }
  public void setTotal(Integer total) { this.total = total; }
}
