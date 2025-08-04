package ucb.ecommerce.inventory.modules.products.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import ucb.ecommerce.inventory.modules.products.domain.Product;
import ucb.ecommerce.inventory.modules.products.domain.ProductRepository;

@Component
public class ProductRepositoryAdapter implements ProductRepository {

  private final ProductJpaRepository repository;

  public ProductRepositoryAdapter(ProductJpaRepository repository) {
    this.repository = repository;
  }

  @Override
  public List<Product> findAll() {
    return repository.findAll().stream()
        .map(p -> new Product(p.getId(), p.getName(), p.getPrice(), p.getStatus()))
        .toList();
  }

  @Override
  public Optional<Product> findById(Long id) {
    Optional<ProductEntity> entity = repository.findById(id);

    if (entity.isEmpty()) {
      return Optional.empty();
    }

    return Optional.of(new Product(entity.get().getId(), entity.get().getName(),
        entity.get().getPrice(), entity.get().getStatus()));
  }

  @Override
  public void save(Product product) {
    ProductEntity entity = new ProductEntity();
    entity.setId(product.id());
    entity.setName(product.name());
    entity.setPrice(product.price());
    entity.setStatus(product.status());

    repository.save(entity);
  }

}
