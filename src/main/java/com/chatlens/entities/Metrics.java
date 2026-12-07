package com.chatlens.entities;

import java.util.ArrayList;

public class Metrics {
    private double total;
    private ArrayList<Double> firstPartial;
    private ArrayList<Double> secondPartial;

    public Metrics(double total, ArrayList<Double> firstPartial, ArrayList<Double> secondPartial) {
        this.total = total;
        this.firstPartial = firstPartial;
        this.secondPartial = secondPartial;
    }

    public Metrics() {}

    public double getTotal() {
        return total;
    }

    public void setTotal(double firstPartial, double secondPartial){
        this.total = firstPartial / secondPartial * 100;
    }

    public ArrayList<Double> getFirstPartial() {
        return firstPartial;
    }

    public void setFirstPartial(ArrayList<Double> firstPartial) {
        this.firstPartial = firstPartial;
    }

    public ArrayList<Double> getSecondPartial() {
        return secondPartial;
    }

    public void setSecondPartial(ArrayList<Double> secondPartial) {
        this.secondPartial = secondPartial;
    }

    @Override
    public String toString() {
        return "Metrics{" +
                "total=" + total +
                ", firstPartial=" + firstPartial +
                ", secondPartial=" + secondPartial +
                '}';
    }
}
