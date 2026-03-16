public class ShippingCostVisitor implements ShippingVisitor {
 

    @Override
    public double visitChair(Chair chair) {
        return 15.00;
    }
 
    @Override
    public double visitSofa(Sofa sofa) {
        return 50.00 + (sofa.getDistanceKm() * 0.10);
    }
 
    @Override
    public double visitTable(Table table) {
        if (table.getSize().equals("large"))  return 60.00;
        if (table.getSize().equals("medium")) return 40.00;
        return 20.00; // small
    }
}