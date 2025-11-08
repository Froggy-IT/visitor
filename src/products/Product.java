package products;

import visitor.ProductVisitor;

public interface Product {
    String getName();
    double getPrice();
    void accept(ProductVisitor visitor);
}
