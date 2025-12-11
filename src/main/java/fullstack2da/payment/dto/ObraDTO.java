package fullstack2da.payment.dto;

public class ObraDTO {
  private Long id;
  private Integer precio;
  private String titulo;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Integer getPrecio() { return precio; }
  public void setPrecio(Integer precio) { this.precio = precio; }
  public String getTitulo() { return titulo; }
  public void setTitulo(String titulo) { this.titulo = titulo; }
}
