package com.test;

// 在线转账支付
public class WireTransfer extends Payment {
    private String bankID;
    private String bankName;

    public WireTransfer(double amount, String bankID, String bankName) {
        super(amount);
        this.paymentType = PaymentType.WIRE_TRANSFER;
        this.bankID = bankID;
        this.bankName = bankName;
    }

    @Override
    public boolean processPayment() {
        // 模拟在线转账处理
        System.out.println("Processing wire transfer...");
        return true;
    }

    // Getter 和 Setter 方法
    public String getBankID() { return bankID; }
    public String getBankName() { return bankName; }

    @Override
    public String toString() {
        return "WireTransfer{" + super.toString() + ", bankID='" + bankID +
                "', bankName='" + bankName + "'}";
    }
}
