package visitor;

import products.Clothing;
import products.Electronics;
import products.Grocery;

public interface ProductVisitor {
    void visit(Electronics electronics);
    void visit(Clothing clothing);
    void visit(Grocery grocery);
}
