public class Table implements Furniture {
    private String name;
    private String size; 
 
    public Table(String name, String size) {
        this.name = name;
        this.size = size;
    }
 
    @Override
    public double accept(ShippingVisitor visitor) {
        return visitor.visitTable(this); // double dispatch
    }
 
    public String getName() { return name; }
    public String getSize() { return size; }
}