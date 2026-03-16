public class Main {
    public static void main(String[] args) {
 
        ShippingVisitor visitor = new ShippingCostVisitor();
 
        Chair chair = new Chair("Office Chair");
        Sofa  sofa  = new Sofa("L-Shape Sofa", 300);   
        Table table = new Table("Dining Table", "large");
 
        System.out.println("=== Furniture Shipping Costs ===");
        System.out.printf("%-20s $%.2f%n", chair.getName(), chair.accept(visitor));
        System.out.printf("%-20s $%.2f%n", sofa.getName(),  sofa.accept(visitor));
        System.out.printf("%-20s $%.2f%n", table.getName(), table.accept(visitor));
    }
}
 