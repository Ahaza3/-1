package com.test;

// 微信支付
public class WeixinPay extends Payment {
    private String number; // 微信账号

    public WeixinPay(double amount, String number) {
        super(amount);
        this.paymentType = PaymentType.WEIXIN_PAY;
        this.number = number;
    }

    @Override
    public boolean processPayment() {
        // 模拟微信支付处理
        System.out.println("Processing WeixinPay payment...");
        return true;
    }

    public String getNumber() { return number; }

    @Override
    public String toString() {
        return "WeixinPay{" + super.toString() + ", number='" + number + "'}";
    }
}
