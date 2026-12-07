package com.enset.observer;

import com.enset.entity.Expedition;

public class InfoClient implements Observer {
    @Override
    public void update(Expedition ex) {
        System.out.println("page info client " + ex.getId());
    }
}
