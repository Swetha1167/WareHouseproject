package com.example.warehouse;

import java.time.LocalDate;

public class WarehouseAppMain {
    public static void main(String[] args) {
        Warehouse wh = new Warehouse("WH-1", "Chennai", 1000);
        LogisticsService logistics = new LogisticsService();

        Item bolts = new Item("SKU100", "Bolts", 12.5, 100, 0.05);
        FragileItem vase = new FragileItem("SKU200", "Glass Vase", 500, 20, 1.0, 0.7);
        PerishableItem yogurt = new PerishableItem("SKU300", "Yogurt", 60, 50, 0.2,
                                                   LocalDate.now().plusDays(5));

        logistics.inbound(wh, bolts, 100);
        logistics.inbound(wh, vase, 10);
        logistics.inbound(wh, yogurt, 30);

        System.out.println("== Stock Snapshot ==");
        System.out.println(wh.snapshot());

        Shipment s1 = new Shipment("SHIP001", "Bengaluru", Carrier.FEDEX, Priority.EXPEDITED);
        s1.addItem(bolts, 50);
        s1.addItem(vase, 5);
        s1.addItem(yogurt, 20);

        logistics.outbound(wh, s1);
        System.out.println("== After Dispatch ==");
        System.out.println(s1);
        System.out.println(wh.snapshot());

        double cost = logistics.shippingCost(s1.totalWeightKg(), 350, s1.getPriority());
        System.out.println("Shipping cost: " + cost);
    }
}
