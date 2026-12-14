package com.mobappdev.ministore;

import java.io.Serializable;

public class Transaction implements Serializable {
    private int id;
    private String trxId;
    private String username;
    private String date;
    private String paymentMethod;
    private int totalPrice;
    private String itemsSummary;

    public Transaction() {
    }

    public Transaction(int id, String trxId, String username, String date, String paymentMethod, int totalPrice, String itemsSummary) {
        this.id = id;
        this.trxId = trxId;
        this.username = username;
        this.date = date;
        this.paymentMethod = paymentMethod;
        this.totalPrice = totalPrice;
        this.itemsSummary = itemsSummary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTrxId() {
        return trxId;
    }

    public void setTrxId(String trxId) {
        this.trxId = trxId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getItemsSummary() {
        return itemsSummary;
    }

    public void setItemsSummary(String itemsSummary) {
        this.itemsSummary = itemsSummary;
    }
}
