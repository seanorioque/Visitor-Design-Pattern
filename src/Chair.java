public class Chair implements Furniture {
    private String name;
 
    public Chair(String name) {
        this.name = name;
    }
 
    @Override
    public double accept(ShippingVisitor visitor) {
        return visitor.visitChair(this); // double dispatch
    }
 
    public String getName() { return name; }
}
 