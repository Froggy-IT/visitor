import products.*;
import visitor.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = List.of(
                new Electronics("Laptop", 1200),
                new Clothing("Jacket", 150),
                new Grocery("Apples", 20)
        );

        ProductVisitor taxVisitor = new TaxVisitor();

        for (Product product : products) {
            product.accept(taxVisitor);
        }
    }
}
