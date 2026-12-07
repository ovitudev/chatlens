package com.chatlens.entities;

import java.util.ArrayList;

public class Csat extends Metrics{
    private String description;

    public Csat(double total, ArrayList<Double> firstPartial, ArrayList<Double> secondPartial, String description) {
        super(total, firstPartial, secondPartial);
        this.description = description;
    }

    public Csat(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
