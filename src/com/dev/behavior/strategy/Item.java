package com.dev.behavior.strategy;

public class Item {
    private int id;
    private String name;

    private int qty;

    public Item(int id, String name, int qty) {
        this.id = id;
        this.name = name;
        this.qty = qty;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQty() {
        return qty;
    }
}