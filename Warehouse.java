package com.example.warehouse;

import java.util.*;

public class Warehouse {
    private final String whId;
    private String location;
    private int capacityUnits;
    private final Map<String, Item> inventory = new HashMap<>();

    public Warehouse(String whId, String location, int capacityUnits) {
        this.whId = whId;
        this.location = location;
        this.capacityUnits = capacityUnits;
    }

    public void addItem(Item item) { inventory.putIfAbsent(item.getSku(), item); }
    public void receive(String sku, int qty) { inventory.get(sku).receive(qty); }
    public void pickPack(String sku, int qty) { inventory.get(sku).pickPack(qty); }

    public String snapshot() {
        StringBuilder sb = new StringBuilder("Warehouse[" + whId + " @ " + location + "]\n");
        for (Item item : inventory.values()) sb.append("  ").append(item).append("\n");
        return sb.toString();
    }
}
