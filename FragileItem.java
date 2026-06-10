package com.example.warehouse;
public class FragileItem extends Item {
    private double extraCareFactor;

    public FragileItem(String sku, String name, double unitPrice, int qtyOnHand, double weightKg, double extraCareFactor) {
        super(sku, name, unitPrice, qtyOnHand, weightKg);
        this.extraCareFactor = extraCareFactor;
    }

    @Override
    public void pickPack(int qty) {
        super.pickPack(qty);
        System.out.println("Handle fragile item with care!");
    }

    @Override
    public double handlingFeePerUnit() {
        return 0.50 + (1.25 * extraCareFactor);
    }
}
