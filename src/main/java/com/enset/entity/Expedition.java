package com.enset.entity;

import com.enset.entity.enumeration.EtatExpedition;
import com.enset.exception.ItiniraireInchangeable;
import com.enset.observer.IObservableExpedition;
import com.enset.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class Expedition implements IObservableExpedition {
    private String id;
    private EtatExpedition etat;
    private Colis colis;
    private List<Trancon> itineraire = new ArrayList<>();
    private List<Observer> subscribers = new ArrayList<>();

    public Expedition(String id, Colis colis) {
        this.id = id;
        this.etat = EtatExpedition.PREPARATION;
        this.colis = colis;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public EtatExpedition getEtat() {
        return etat;
    }

    public void setEtat(EtatExpedition etat) {
        this.etat = etat;
    }

    public Colis getColis() {
        return colis;
    }

    public void setColis(Colis colis) {
        this.colis = colis;
    }

    public void addTrancon(Trancon trancon) {
        if(etat != EtatExpedition.PREPARATION) {
            throw new ItiniraireInchangeable("impossible de changer l'itineraire");
        }
        itineraire.add(trancon);
    }

    public double estimerCout() {
        double somme = 0;
        for (Trancon trancon : itineraire) {
            somme += trancon.calculerCout();
        }
        return somme;
    }

    public void expedier() {
        if (itineraireIsValid()) {
            this.etat = EtatExpedition.EN_TRANSIT;
            notifier();
        }
    }

    public void confirmerLivraison() {
        this.etat = EtatExpedition.LIVREE;
        notifier();
    }

    @Override
    public String toString() {
        return "Expedition{" +
                "id='" + id + '\'' +
                ", etat=" + etat +
                ", colis=" + colis +
                ", itineraire=" + itineraire +
                '}';
    }

    @Override
    public void addObserver(Observer observer) {
        subscribers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
       subscribers.remove(observer);
    }

    @Override
    public void notifier() {
        for (Observer observer : subscribers) {
            observer.update(this);
        }
    }


    private boolean itineraireIsValid() {
        return true;
    }
}
