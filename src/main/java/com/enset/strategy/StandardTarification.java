package com.enset.strategy;

public class StandardTarification implements ITarificationPolitique {
    @Override
    public double calculerTarif(double poids, double distance) {
        return 5 + 0.08 * distance + 1.50 * poids;
    }
}
