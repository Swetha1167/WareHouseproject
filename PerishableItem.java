package com.example.warehouse;

import java.time.LocalDate;

public class PerishableItem extends Item {
    private LocalDate expiryDate;

    public PerishableItem(String sku, String name, double unitPrice, int qtyOnHand, double weightKg, LocalDate expiryDate) {
        super(sku, name, unitPrice, qtyOnHand, weightKg);
        this.expiryDate = expiryDate;
    }

    @Override
    public void pickPack(int qty) {
        if (LocalDate.now().isAfter(expiryDate)) {
            throw new IllegalStateException("Item expired!");
        }
        super.pickPack(qty);
    }

    @Override
    public double handlingFeePerUnit() {
        return 1.00;
    }
}
