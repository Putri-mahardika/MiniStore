package com.mobappdev.ministore;

import java.io.Serializable;

public class OrderItem implements Serializable {
    private int productId;
    private String productName;
    private int unitPrice;
    private int quantity;
    private int subtotal;

    public OrderItem(int productId, String productName, int unitPrice, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.subtotal = unitPrice * quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getSubtotal() {
        return subtotal;
    }
}
