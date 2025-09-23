package com.enigma.cashflow.model;

import com.enigma.cashflow.service.CsvPersistable;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Transaction implements CsvPersistable {
    private long id;
    private LocalDate date;
    private String description;
    private BigDecimal amount;
    private TransactionType type;

    public enum TransactionType{
        IN,
        OUT
    }

    public Transaction(LocalDate date, String description, BigDecimal amount, TransactionType type) {
        this.date = date == null ? LocalDate.now() : date;
        this.description = description;
        this.amount = amount;
        this.type = type;
    }
    public Transaction(String description, BigDecimal amount, TransactionType type) {
        this.date = LocalDate.now();
        this.description = description;
        this.amount = amount;
        this.type = type;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public abstract TransactionType getType();

    @Override
    public String toCSV(){
        return id + "," + date.toString() + "," + description + "," + amount.toString() + "," + type.toString();
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", date=" + date +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", type=" + type +
                '}';
    }
}
