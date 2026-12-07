package com.enset.entity;

import com.enset.strategy.ITarificationPolitique;
import com.enset.strategy.StandardTarification;

public class Trancon {
    private double distance;
    private double cout;
    private Site siteDepart;
    private Site siteArrivee;
    private Expedition expedition;
    private ITarificationPolitique tarificationPolitique = new StandardTarification();


    public Trancon(double distance, double cout, Site siteDepart, Site siteArrivee) {
        this.distance = distance;
        this.cout = cout;
        this.siteDepart = siteDepart;
        this.siteArrivee = siteArrivee;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getCout() {
        return cout;
    }

    public void setCout(double cout) {
        this.cout = cout;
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

    public void calculerCout() {
        cout = tarificationPolitique.calculerTarif(expedition.getColis().getPoids(), distance);
    }

    @Override
    public String toString() {
        return "Trancon{" +
                "distance=" + distance +
                ", cout=" + cout +
                ", siteDepart=" + siteDepart +
                ", siteArrivee=" + siteArrivee +
                ", tarificationPolitique=" + tarificationPolitique +
                '}';
    }
}
