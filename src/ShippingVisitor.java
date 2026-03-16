public interface ShippingVisitor {
    double visitChair(Chair chair);
    double visitSofa(Sofa sofa);
    double visitTable(Table table);
}