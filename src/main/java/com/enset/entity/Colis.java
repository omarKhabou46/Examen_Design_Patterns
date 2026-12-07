package com.enset.entity;

public class Colis {
    private String reference;
    private double poids;

    public Colis(String reference, double poids) {
        this.reference = reference;
        this.poids = poids;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    @Override
    public String toString() {
        return "Colis{" +
                "reference='" + reference + '\'' +
                ", poids=" + poids +
                '}';
    }
}
