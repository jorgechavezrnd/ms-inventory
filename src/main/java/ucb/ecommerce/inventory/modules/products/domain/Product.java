package ucb.ecommerce.inventory.modules.products.domain;

public final class Product {

  private final Long id;
  private final String name;
  private final Double price;
  private ProductStatus status;

  public Product(Long id, String name, Double price, ProductStatus status) {
    this.id = id;
    this.name = name;
    this.price = price;
    this.status = status;
  }

  public Long id() {
    return id;
  }

  public String name() {
    return name;
  }

  public Double price() {
    return price;
  }

  public ProductStatus status() {
    return status;
  }

  public void reserve() {
    this.status = ProductStatus.R;
  }

}
