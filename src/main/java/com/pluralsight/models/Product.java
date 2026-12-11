package com.pluralsight.models;

public class Product {
    private int producId;
    private String productName;
    private double unitPrice;
    private int unitInStock;

    public Product(int producId, String productName, double unitPrice, int unitInStock) {
        this.producId = producId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.unitInStock = unitInStock;
    }

    public int getProducId() {
        return producId;
    }

    public void setProducId(int producId) {
        this.producId = producId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getUnitInStock() {
        return unitInStock;
    }

    public void setUnitInStock(int unitInStock) {
        this.unitInStock = unitInStock;
    }

    @Override
    public String toString() {
        return "Product{" +
                "producId=" + producId +
                ", productName='" + productName + '\'' +
                ", unitPrice=" + unitPrice +
                ", unitInStock=" + unitInStock +
                '}';
    }
}
