package com.factory.model;

public class Material {
    private final String id;
    private final String name;
    private final String category;
    private double price;
    private int quantity;
    private int minQuantity;

    public Material(String id, String name, String category, double price, int quantity, int minQuantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minQuantity = minQuantity;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCategory() {
        return this.category;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getMinQuantity() {
        return this.minQuantity;
    }

    public void setMinQuantity(int minQuantity) {
        this.minQuantity = minQuantity;
    }

    public boolean hasEnough(int required) {
        return this.quantity >= required;
    }

    public void consume(int amount) {
        if (amount > this.quantity) {
            throw new IllegalStateException("Not enough material: " + this.name);
        } else {
            this.quantity -= amount;
        }
    }

    public String toString() {
        return "Item{id='" + this.id + '\'' + ", name='" + this.name + '\'' + ", category='" + this.category + '\'' + ", price=" + this.price + ", quantity=" + this.quantity + ", minQuantity=" + this.minQuantity + '}';
    }
}
