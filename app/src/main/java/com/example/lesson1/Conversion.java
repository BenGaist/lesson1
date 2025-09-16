package com.example.lesson1;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "conversions")
public class Conversion {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public double amount;
    public String fromCurrency;
    public String toCurrency;
    public double result;

    public Conversion(double amount, String fromCurrency, String toCurrency, double result) {
        this.amount = amount;
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.result = result;
    }
}

