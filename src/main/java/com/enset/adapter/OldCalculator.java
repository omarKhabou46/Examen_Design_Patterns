package com.enset.adapter;

public class OldCalculator {

    public double prixCentimes(double poidsGrammes, double distanceKm) {
        return 20 + 8.2 * distanceKm + poidsGrammes * 2;
    }
}
