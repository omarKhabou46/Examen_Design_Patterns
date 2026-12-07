package com.enset.entity;

import com.enset.entity.enumeration.EtatExpedition;

import java.util.ArrayList;
import java.util.List;

public class Expedition {
    private String id;
    private EtatExpedition etat;
    private Colis colis;
    private List<Trancon> itinéraire = new ArrayList<>();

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
        itinéraire.add(trancon);
    }
}
