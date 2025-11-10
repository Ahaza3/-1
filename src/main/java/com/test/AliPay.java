package com.test;

// 支付宝支付
public class AliPay extends Payment {
    private String number; // 支付宝账号

    public AliPay(double amount, String number) {
        super(amount);
        this.paymentType = PaymentType.ALIPAY;
        this.number = number;
    }

    @Override
    public boolean processPayment() {
        // 模拟支付宝支付处理
        System.out.println("Processing AliPay payment...");
        return true;
    }

    public String getNumber() { return number; }

    @Override
    public String toString() {
        return "AliPay{" + super.toString() + ", number='" + number + "'}";
    }
}
