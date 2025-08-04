package ucb.ecommerce.inventory.modules.products.infrastructure.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ucb.ecommerce.inventory.modules.products.application.find.ProductsFinder;
import ucb.ecommerce.inventory.modules.products.application.reserve.ProductReserver;
import ucb.ecommerce.inventory.modules.products.domain.ProductRepository;

@Configuration
public class ProductsConfiguration {

  @Bean
  public ProductsFinder productsFinder(ProductRepository productRepository) {
    return new ProductsFinder(productRepository);
  }

  @Bean
  public ProductReserver productReserver(ProductRepository productRepository) {
    return new ProductReserver(productRepository);
  }

}
