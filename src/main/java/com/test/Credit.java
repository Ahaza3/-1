package com.test;

import java.util.Date;

// 信用卡支付
public class Credit extends Payment {
    private String number;
    private String type; // 如VISA, MasterCard等
    private Date expireDate;

    public Credit(double amount, String number, String type, Date expireDate) {
        super(amount);
        this.paymentType = PaymentType.CREDIT;
        this.number = number;
        this.type = type;
        this.expireDate = expireDate;
    }

    @Override
    public boolean processPayment() {
        // 模拟信用卡支付处理
        System.out.println("Processing credit card payment...");
        // 实际实现中这里会有支付网关调用等
        return true;
    }

    // Getter 和 Setter 方法
    public String getNumber() { return number; }
    public String getType() { return type; }
    public Date getExpireDate() { return expireDate; }

    @Override
    public String toString() {
        return "Credit{" + super.toString() + ", number='" + number +
                "', type='" + type + "', expireDate=" + expireDate + "}";
    }
}
