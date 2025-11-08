package visitor;

import products.Clothing;
import products.Electronics;
import products.Grocery;

public class TaxVisitor implements ProductVisitor {

    @Override
    public void visit(Electronics electronics) {
        double tax = electronics.getPrice() * 0.15;
        System.out.println("Tax for " + electronics.getName() + ": " + tax);
    }

    @Override
    public void visit(Clothing clothing) {
        double tax = clothing.getPrice() * 0.10;
        System.out.println("Tax for " + clothing.getName() + ": " + tax);
    }

    @Override
    public void visit(Grocery grocery) {
        double tax = grocery.getPrice() * 0.05;
        System.out.println("Tax for " + grocery.getName() + ": " + tax);
    }
}
