package ucb.ecommerce.inventory.controllers.products;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ucb.ecommerce.inventory.modules.products.application.reserve.ProductReserver;

@RestController
@RequestMapping("/products")
public class ProductPostController {

  private final ProductReserver reserver;

  public ProductPostController(ProductReserver reserver) {
    this.reserver = reserver;
  }

  @PostMapping("/reserve")
  public ResponseEntity<?> reserveProducts(@RequestBody ReserveProductsRequest request) {

    request.productIds().forEach(reserver::reserve);

    return ResponseEntity.ok().build();

  }

}
