package com.enset.entity;

public class Trancon {
    private double distance;
    private double cout;
    private Site siteDepart;
    private Site siteArrivee;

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
}
