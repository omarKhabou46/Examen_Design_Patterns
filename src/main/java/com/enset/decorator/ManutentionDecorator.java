package com.enset.decorator;

import com.enset.entity.Trancon;

public class ManutentionDecorator extends TranconDecorator {

    public ManutentionDecorator(Trancon trancon) {
        super(trancon);
    }

    @Override
    public double calculerCout() {
        return 7.0 + getTrancon().calculerCout();
    }

}
