package ucb.ecommerce.inventory.controllers.products;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ucb.ecommerce.inventory.modules.products.application.find.ProductsFinder;
import ucb.ecommerce.inventory.modules.products.domain.Product;

@RestController
@RequestMapping("/products")
public class ProductGetController {

  private final ProductsFinder productsFinder;

  public ProductGetController(ProductsFinder productsFinder) {
    this.productsFinder = productsFinder;
  }

  @GetMapping
  public ResponseEntity<List<ProductResponse>> getAllProducts() {
    List<Product> products = productsFinder.findAll();

    if (products.isEmpty()) {
      return ResponseEntity.noContent().build();
    }

    List<ProductResponse> productResponses = products.stream()
        .map(this::toResponse)
        .toList();

    return ResponseEntity.ok(productResponses);
  }

  private ProductResponse toResponse(Product product) {
    return new ProductResponse(
        product.id(),
        product.name(),
        product.price(),
        product.status()
    );
  }

}
