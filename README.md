# Furniture Shipping Visitor Design Pattern 
---

## Problem Statement

An e-commerce platform sells various furniture types  chairs, tables, sofas, and more. Each type has its own shipping cost logic:

- **Chairs** are lightweight → flat rate
- **Sofas** are bulky → distance-based calculation
- **Tables** are charged by size → small / medium / large tiers

Embedding shipping logic directly inside each furniture class creates tight coupling and makes it hard to add new furniture types or new pricing strategies in the future.

**Solution:** The Visitor pattern separates the shipping cost algorithm from the furniture data classes entirely.

---

## Visitor Pattern — Role Map

| Pattern Role | Class / Interface |
|---|---|
| Visitor Interface | `ShippingVisitor` |
| Concrete Visitor | `ShippingCostVisitor` |
| Element Interface | `Furniture` |
| Concrete Element | `Chair` | 
| Concrete Element | `Sofa` | 
| Concrete Element | `Table` |
| Client | `Main` | *(default)* |

> No abstract classes are used anywhere. All roles are fulfilled with interfaces and concrete classes only.

---

## Project Structure

```
furniture-shipping/
├── src/
│   |
│   ├── ShippingVisitor.java        
│   └── ShippingCostVisitor.java    
│   |
│   ├── Furniture.java             
│   ├── Chair.java                 
│   ├── Sofa.java                   
│   |── Table.java                 
│   |── Main.java                     
```

---

## How It Works

The key mechanism is **double dispatch** — two method calls that together resolve both the visitor type and the element type at runtime:

```
chair.accept(visitor)
  └─▶ visitor.visitChair(this)   ← lands in the exact right method
```

This eliminates `instanceof` checks and keeps all pricing logic in one place.

### Shipping Cost Formulas

| Furniture | Logic |
|---|---|
| Chair | Flat rate: **$15.00** |
| Sofa | `$50.00 base + ($0.10 × distance in km)` |
| Table | Small → **$20**, Medium → **$40**, Large → **$60** |

---

## Sample Output

```
=== Furniture Shipping Costs ===
Office Chair         $15.00
L-Shape Sofa         $80.00
Dining Table         $60.00
```

> Sofa cost breakdown: `$50.00 + (300 km × $0.10) = $80.00`

---

## Key Design Benefits

**Open/Closed Principle** — Adding a new pricing strategy (e.g. express shipping, international rates) requires only one new class that implements `ShippingVisitor`. No existing furniture class is touched.

**Single Responsibility** — Furniture classes are pure data holders. All pricing logic lives exclusively in visitor classes.

**No abstract classes** — Every role is fulfilled with `interface` only, keeping the design flat and easy to follow.

No other existing files change.

---

## Class Diagram

![Alt text](VisitorDesignPattern.png)
---
