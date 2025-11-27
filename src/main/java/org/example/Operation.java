package org.example;

import java.time.LocalDate;

public class Operation {
    private LocalDate date;
    private double montant;
    private String type;

    public Operation(LocalDate date, double montant, String type) {
        this.date = date;
        this.montant = montant;
        this.type = type;
    }

    public LocalDate getDate() { return date; }
    public double getMontant() { return montant; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return date + " - " + type + " : " + montant + " DH";
    }
}

