package com.test;

// 现金支付
public class Cash extends Payment {
    private double cashTendered; // 实际支付现金金额

    public Cash(double amount, double cashTendered) {
        super(amount);
        this.paymentType = PaymentType.CASH;
        this.cashTendered = cashTendered;
    }

    @Override
    public boolean processPayment() {
        // 现金支付处理
        System.out.println("Processing cash payment...");
        if (cashTendered >= amount) {
            double change = cashTendered - amount;
            if (change > 0) {
                System.out.println("Return change: " + change);
            }
            return true;
        }
        return false; // 支付金额不足
    }

    public double getCashTendered() { return cashTendered; }

    @Override
    public String toString() {
        return "Cash{" + super.toString() + ", cashTendered=" + cashTendered + "}";
    }
}
