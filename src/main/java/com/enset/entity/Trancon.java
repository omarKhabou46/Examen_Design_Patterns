package com.enset.entity;

import com.enset.strategy.ITarificationPolitique;
import com.enset.strategy.StandardTarification;

public class Trancon {
    private double distance;
    private Site siteDepart;
    private Site siteArrivee;
    private Expedition expedition;
    private ITarificationPolitique tarificationPolitique = new StandardTarification();

    public Trancon() {
    }

    public Trancon(double distance, Site siteDepart, Site siteArrivee) {
        this.distance = distance;
        this.siteDepart = siteDepart;
        this.siteArrivee = siteArrivee;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public Site getSiteDepart() {
        return siteDepart;
    }

    public void setSiteDepart(Site siteDepart) {
        this.siteDepart = siteDepart;
    }

    public Site getSiteArrivee() {
        return siteArrivee;
    }

    public void setSiteArrivee(Site siteArrivee) {
        this.siteArrivee = siteArrivee;
    }

    public void setExpedition(Expedition expedition) {
        this.expedition = expedition;
    }

    public double calculerCout() {
        return tarificationPolitique.calculerTarif(expedition.getColis().getPoids(), distance);
    }

    @Override
    public String toString() {
        return "Trancon{" +
                "distance=" + distance +
                ", siteDepart=" + siteDepart +
                ", siteArrivee=" + siteArrivee +
                ", tarificationPolitique=" + tarificationPolitique +
                '}';
    }
}
