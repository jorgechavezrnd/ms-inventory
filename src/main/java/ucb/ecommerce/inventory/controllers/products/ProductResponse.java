package ucb.ecommerce.inventory.controllers.products;

import ucb.ecommerce.inventory.modules.products.domain.ProductStatus;

public class ProductResponse {

  private Long id;
  private String name;
  private Double price;
  private ProductStatus status;

  public ProductResponse(Long id, String name, Double price, ProductStatus status) {
    this.id = id;
    this.name = name;
    this.price = price;
    this.status = status;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Double getPrice() {
    return price;
  }

  public void setPrice(Double price) {
    this.price = price;
  }

  public ProductStatus getStatus() {
    return status;
  }

  public void setStatus(ProductStatus status) {
    this.status = status;
  }

}
