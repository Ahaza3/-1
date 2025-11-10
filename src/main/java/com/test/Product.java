package com.test;
public class Product {
    private String title;
    private double weight; // 单位：kg
    private String description;
    private double unitPrice; // 单价

    public Product(String title, double weight, String description, double unitPrice) {
        this.title = title;
        this.weight = weight;
        this.description = description;
        this.unitPrice = unitPrice;
    }

    // 根据数量获取价格
    public double getPriceForQuantity(int quantity) {
        return unitPrice * quantity;
    }

    // 获取重量
    public double getWeight() {
        return weight;
    }

    // Getter 和 Setter 方法
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public void setWeight(double weight) { this.weight = weight; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Product{title='" + title + "', weight=" + weight +
                ", price=" + unitPrice + "}";
    }
}