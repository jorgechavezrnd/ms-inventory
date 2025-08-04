package ucb.ecommerce.inventory.modules.products.domain;

public enum ProductStatus {
  A("Available"),
  R("Reserved"),
  S("Sold"),;

  private final String description;

  ProductStatus(String description) {
    this.description = description;
  }

  public String getDescription() {
    return description;
  }
}
