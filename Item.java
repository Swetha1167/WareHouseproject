package com.example.warehouse;

public class Item {
    private final String sku;
    private String name;
    private double unitPrice;
    private int qtyOnHand;
    private double weightKg;

    public Item(String sku, String name, double unitPrice, int qtyOnHand, double weightKg) {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("SKU required");
        this.sku = sku;
        this.name = name;
        this.unitPrice = unitPrice;
        this.qtyOnHand = qtyOnHand;
        this.weightKg = weightKg;
    }

    public void receive(int qty) {
        qtyOnHand += qty;
    }

    public void pickPack(int qty) {
        if (qty > qtyOnHand) throw new IllegalStateException("Not enough stock of " + sku);
        qtyOnHand -= qty;
    }

    public double handlingFeePerUnit() { return 0.50; }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public int getQtyOnHand() { return qtyOnHand; }
    public double getWeightKg() { return weightKg; }

    @Override
    public String toString() {
        return "Item{sku='" + sku + "', name='" + name + "', qty=" + qtyOnHand + "}";
    }
}
