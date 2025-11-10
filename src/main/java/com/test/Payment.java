package com.test;
import java.util.Date;
public abstract class Payment {
    protected double amount;
    protected PaymentType paymentType;
    protected Date paymentDate;

    public Payment(double amount) {
        this.amount = amount;
        this.paymentDate = new Date();
    }

    // Getter 和 Setter 方法
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public PaymentType getPaymentType() { return paymentType; }
    public Date getPaymentDate() { return paymentDate; }

    // 抽象方法：处理支付
    public abstract boolean processPayment();

    @Override
    public String toString() {
        return "Payment{amount=" + amount + ", type=" + paymentType +
                ", date=" + paymentDate + "}";
    }
}

