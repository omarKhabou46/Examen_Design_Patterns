package com.enset.observer;

import com.enset.entity.Expedition;

public class TableauDeBoard implements Observer {
    @Override
    public void update(Expedition ex) {
        System.out.println(" tableau de board ");
        System.out.println("couts de tous les trancons : " + ex.estimerCout());
    }
}
