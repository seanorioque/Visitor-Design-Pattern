public class Sofa implements Furniture {
    private String name;
    private double distanceKm;
 
    public Sofa(String name, double distanceKm) {
        this.name = name;
        this.distanceKm = distanceKm;
    }
 
    @Override
    public double accept(ShippingVisitor visitor) {
        return visitor.visitSofa(this); // double dispatch
    }
 
    public String getName()       { return name; }
    public double getDistanceKm() { return distanceKm; }
}