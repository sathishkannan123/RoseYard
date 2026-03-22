package com.flowershop.controllers;

import javafx.beans.property.*;

public class CartItem {
    private final StringProperty productName;
    private final IntegerProperty quantity;
    private final DoubleProperty price;
    private final DoubleProperty total;

    public CartItem(String name, int qty, double price) {
        this.productName = new SimpleStringProperty(name);
        this.quantity = new SimpleIntegerProperty(qty);
        this.price = new SimpleDoubleProperty(price);
        this.total = new SimpleDoubleProperty(qty * price);
        this.quantity.addListener((obs, oldVal, newVal) -> updateTotal());
    }

    private void updateTotal() {
        total.set(quantity.get() * price.get());
    }

    public String getProductName() { return productName.get(); }
    public int getQuantity() { return quantity.get(); }
    public double getPrice() { return price.get(); }
    public double getTotal() { return total.get(); }

    public void setQuantity(int q) { this.quantity.set(q); }

    public StringProperty productNameProperty() { return productName; }
    public IntegerProperty quantityProperty() { return quantity; }
    public DoubleProperty priceProperty() { return price; }
    public DoubleProperty totalProperty() { return total; }
}

