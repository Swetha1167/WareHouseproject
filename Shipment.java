 package com.example.warehouse;

import java.util.*;

public class Shipment {
    private final String shipId;
    private String destination;
    private final List<Item> items = new ArrayList<>();
    private ShipmentStatus status = ShipmentStatus.CREATED;
    private Carrier carrier;
    private Priority priority;

    public Shipment(String shipId, String destination, Carrier carrier, Priority priority) {
        this.shipId = shipId;
        this.destination = destination;
        this.carrier = carrier;
        this.priority = priority;
    }

    public void addItem(Item item, int qty) {
        for (int i = 0; i < qty; i++) items.add(item);
    }

    public void pickPackFrom(Warehouse wh) {
        for (Item item : items) {
            wh.pickPack(item.getSku(), 1);
        }
    }

    public void dispatch() { status = ShipmentStatus.IN_TRANSIT; }
    public void updateStatus(ShipmentStatus s) { status = s; }

    public double totalWeightKg() {
        return items.stream().mapToDouble(Item::getWeightKg).sum();
    }

    public Carrier getCarrier() { return carrier; }
    public Priority getPriority() { return priority; }
    public ShipmentStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "Shipment{id=" + shipId + ", dest=" + destination + ", status=" + status + "}";
    }
}
