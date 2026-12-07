package com.enset.strategy;

public class ExpressTarification implements ITarificationPolitique {
    @Override
    public double calculerTarif(double poids, double distance) {
        return 10 + 0.12 * distance + 2 * poids;
    }
}
