package ucb.ecommerce.inventory.modules.products.application.find;

import java.util.List;

import ucb.ecommerce.inventory.modules.products.domain.Product;
import ucb.ecommerce.inventory.modules.products.domain.ProductRepository;

public final class ProductsFinder {

  private final ProductRepository repository;

  public ProductsFinder(ProductRepository repository) {
    this.repository = repository;
  }

  public List<Product> findAll() {
    return repository.findAll();
  }

}
