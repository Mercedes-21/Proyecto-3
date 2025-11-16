package com.example.cosmeticos_mercy.models;

public class Sale {
    private int id;
    private String customerName;
    private String date;
    private double total;
    private String notes;

    public Sale() {
    }

    public Sale(int id, String customerName, String date, double total, String notes) {
        this.id = id;
        this.customerName = customerName;
        this.date = date;
        this.total = total;
        this.notes = notes;
    }

    public Sale(String customerName, String date, double total, String notes) {
        this.customerName = customerName;
        this.date = date;
        this.total = total;
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}

