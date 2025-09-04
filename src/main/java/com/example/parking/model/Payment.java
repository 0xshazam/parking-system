package com.example.parking.model;


import java.time.LocalDateTime;

public class Payment {
    private int paymentId;
    private int sessionId;
//    private PaymentMethod paymentMethod;
    private LocalDateTime paymentDate;
    private boolean isPaid;
    private double billAmount;

    public enum PaymentMethod{
        CASH, CARD;
    }

    //Constructors
    public Payment() {};
    public Payment(int paymentId, int sessionId, LocalDateTime paymentDate, boolean isPaid, double billAmount) {
        this.paymentId = paymentId;
        this.sessionId = sessionId;
//        this.paymentMethod = PaymentMethod.valueOf(paymentMethod);
        this.paymentDate = paymentDate;
        this.isPaid = isPaid;
        this.billAmount = billAmount;
    }

    //Getters and Setters

    public int getPaymentId() {
        return paymentId;
    }
    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getSessionId() {
        return sessionId;
    }
    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
    }

//    public PaymentMethod getPaymentMethod() {
//        return paymentMethod;
//    }
//    public void setPaymentMethod(String paymentMethod) {
//        this.paymentMethod = PaymentMethod.valueOf(paymentMethod);
//    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public double getBillAmount() {
        return billAmount;
    }
    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }

    public boolean isPaid() {
        return isPaid;
    }
    public void setPaid(boolean paid) {
        isPaid = paid;
    }
}
