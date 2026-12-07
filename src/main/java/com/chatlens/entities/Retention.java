package com.chatlens.entities;

import java.util.ArrayList;

public class Retention extends Metrics{
    public Retention(double total, ArrayList<Double> firstPartial, ArrayList<Double> secondPartial) {
        super(total, firstPartial, secondPartial);
    }

    public Retention() {}
}
