package com.enset.decorator;

import com.enset.entity.Trancon;

public abstract class TranconDecorator extends Trancon {

    private Trancon trancon;

    public TranconDecorator(Trancon trancon) {
        this.trancon = trancon;
    }

    public Trancon getTrancon() {
        return trancon;
    }
}
