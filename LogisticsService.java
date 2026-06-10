package com.example.warehouse;

public class LogisticsService {
    private double baseRatePerKg = 12.0;

    public void inbound(Warehouse wh, Item item, int qty) {
        wh.addItem(item);
        wh.receive(item.getSku(), qty);
    }

    public void outbound(Warehouse wh, Shipment shipment) {
        shipment.pickPackFrom(wh);
        shipment.dispatch();
    }

    public double shippingCost(double weightKg) {
        return weightKg * baseRatePerKg;
    }
    public double shippingCost(double weightKg, double distanceKm, Priority priority) {
        double factor = (priority == Priority.STANDARD ? 1.0 :
                        priority == Priority.EXPEDITED ? 1.3 : 1.8);
        return shippingCost(weightKg) * (1 + distanceKm/1000.0) * factor;
    }
}
