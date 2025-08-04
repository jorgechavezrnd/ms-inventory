package ucb.ecommerce.inventory.modules.products.domain;

public final class ProductNotExist extends RuntimeException {

  public ProductNotExist(Long id) {
    super("Product not exist with id: " + id);
  }

}
