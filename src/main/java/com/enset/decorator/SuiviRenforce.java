package com.enset.decorator;

import com.enset.entity.Trancon;

public class SuiviRenforce extends TranconDecorator {

    public SuiviRenforce(Trancon trancon) {
        super(trancon);
    }

    @Override
    public double calculerCout() {
        return 3.0 + getTrancon().calculerCout();
    }

}
