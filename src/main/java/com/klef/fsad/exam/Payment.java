package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "amount")
    private double amount;

    @Column(name = "status")
    private String status;

    @Column(name = "payment_date")
    private LocalDate paymentDate;

    @Column(name = "payment_mode")
    private String paymentMode;

    // -------- Constructors --------
    public Payment() {}

    public Payment(String name, double amount, String status,
                   LocalDate paymentDate, String paymentMode) {
        this.name        = name;
        this.amount      = amount;
        this.status      = status;
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }

    // -------- Getters & Setters --------
    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public String getName()                   { return name; }
    public void setName(String name)          { this.name = name; }

    public double getAmount()                 { return amount; }
    public void setAmount(double amount)      { this.amount = amount; }

    public String getStatus()                 { return status; }
    public void setStatus(String status)      { this.status = status; }

    public LocalDate getPaymentDate()                   { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate)   { this.paymentDate = paymentDate; }

    public String getPaymentMode()                      { return paymentMode; }
    public void setPaymentMode(String paymentMode)      { this.paymentMode = paymentMode; }

    @Override
    public String toString() {
        return "Payment [id=" + id +
               ", name=" + name +
               ", amount=" + amount +
               ", status=" + status +
               ", paymentDate=" + paymentDate +
               ", paymentMode=" + paymentMode + "]";
    }
}