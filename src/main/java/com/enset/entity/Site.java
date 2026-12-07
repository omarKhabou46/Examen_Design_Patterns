package com.enset.entity;

import com.enset.entity.enumeration.TypeSite;

public class Site {
    private String code;
    private String nom;
    private TypeSite type;

    public Site(String code, String nom, TypeSite type) {
        this.code = code;
        this.nom = nom;
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public TypeSite getType() {
        return type;
    }

    public void setType(TypeSite type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Site{" +
                "code='" + code + '\'' +
                ", nom='" + nom + '\'' +
                ", type=" + type +
                '}';
    }
}
