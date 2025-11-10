package com.test;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private Date createDate;
    private OrderStatus status;
    private Customer customer;
    private List<OrderDetail> orderDetails;
    private Payment payment;

    public Order(Customer customer) {
        this.createDate = new Date();
        this.status = OrderStatus.CREATE;
        this.customer = customer;
        this.orderDetails = new ArrayList<>();
    }

    // 添加订单详情
    public void addOrderDetail(Product product, int quantity) {
        OrderDetail orderDetail = new OrderDetail(this, product, quantity);
        this.orderDetails.add(orderDetail);
    }

    // 计算订单总金额
    public double calculateTotalAmount() {
        double total = 0.0;
        for (OrderDetail detail : orderDetails) {
            total += detail.calculateSubTotal();
        }
        return total;
    }

    // 计算订单总重量
    public double calculateTotalWeight() {
        double totalWeight = 0.0;
        for (OrderDetail detail : orderDetails) {
            totalWeight += detail.calculateWeight();
        }
        return totalWeight;
    }

    // 设置支付
    public void setPayment(Payment payment) {
        this.payment = payment;
        if (payment != null) {
            this.status = OrderStatus.PAID;
        }
    }

    // 更新订单状态
    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }

    // Getter 和 Setter 方法
    public Date getCreateDate() { return createDate; }
    public OrderStatus getStatus() { return status; }
    public Customer getCustomer() { return customer; }
    public List<OrderDetail> getOrderDetails() { return new ArrayList<>(orderDetails); }
    public Payment getPayment() { return payment; }

    @Override
    public String toString() {
        return "Order{createDate=" + createDate + ", status=" + status +
                ", totalAmount=" + calculateTotalAmount() +
                ", items=" + orderDetails.size() + "}";
    }
}