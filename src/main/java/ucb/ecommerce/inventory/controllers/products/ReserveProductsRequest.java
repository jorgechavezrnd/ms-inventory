package ucb.ecommerce.inventory.controllers.products;

import java.util.List;

public class ReserveProductsRequest {

  private List<Long> productIds;

  public ReserveProductsRequest() {}

  public List<Long> productIds() {
    return productIds;
  }

  public void setProductIds(List<Long> productIds) {
    this.productIds = productIds;
  }

}
