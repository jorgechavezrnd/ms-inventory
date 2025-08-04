package ucb.ecommerce.inventory.modules.products.application.reserve;

import ucb.ecommerce.inventory.modules.products.domain.Product;
import ucb.ecommerce.inventory.modules.products.domain.ProductNotExist;
import ucb.ecommerce.inventory.modules.products.domain.ProductRepository;

public class ProductReserver {

  private final ProductRepository repository;

  public ProductReserver(ProductRepository repository) {
    this.repository = repository;
  }

  public void reserve(Long productId) {
    Product product = repository.findById(productId)
        .orElseThrow(() -> new ProductNotExist(productId));

    product.reserve();

    repository.save(product);
  }

}
