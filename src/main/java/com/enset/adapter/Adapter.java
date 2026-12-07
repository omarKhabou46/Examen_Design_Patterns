package com.enset.adapter;

import com.enset.strategy.ITarificationPolitique;

public class Adapter implements ITarificationPolitique {

    private OldCalculator oldCalculator = new OldCalculator();

    @Override
    public double calculerTarif(double poids, double distance) {
        // convertir vers DH
        return oldCalculator.prixCentimes((poids * 1000), distance) / 20.0;
    }
}
