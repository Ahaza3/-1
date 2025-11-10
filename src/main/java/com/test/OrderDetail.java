package com.test;

public class OrderDetail {
    private Order order;
    private Product product;
    private int quantity;

    public OrderDetail(Order order, Product product, int quantity) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
    }

    // 计算小计金额
    public double calculateSubTotal() {
        return product.getPriceForQuantity(quantity);
    }

    // 计算总重量
    public double calculateWeight() {
        return product.getWeight() * quantity;
    }

    // Getter 和 Setter 方法
    public Order getOrder() { return order; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "OrderDetail{product='" + product.getTitle() + "', quantity=" + quantity +
                ", subTotal=" + calculateSubTotal() + "}";
    }
}
