package com.test;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String contact;
    private String deliveryAddress;
    private boolean active;
    private List<Order> orders;

    public Customer(String name, String contact, String deliveryAddress) {
        this.name = name;
        this.contact = contact;
        this.deliveryAddress = deliveryAddress;
        this.active = true;
        this.orders = new ArrayList<>();
    }

    // 创建订单
    public Order createOrder() {
        Order order = new Order(this);
        this.orders.add(order);
        return order;
    }

    // Getter 和 Setter 方法
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public List<Order> getOrders() { return new ArrayList<>(orders); }

    @Override
    public String toString() {
        return "Customer{name='" + name + "', contact='" + contact +
                "', active=" + active + ", orders=" + orders.size() + "}";
    }
}
