package com.chatlens.controllers;

import com.chatlens.entities.Retention;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;

//Passar para o service as regras de negócio
@Controller
public class RetentionController {
    private Retention rt = new Retention();
    private ArrayList<Double> sum = new ArrayList<Double>();

    public void registerRetention(double firstPartial, double secondPartial){

        rt.getFirstPartial().add(firstPartial);
        rt.getSecondPartial().add(secondPartial);

    }

    public double calculateRetention(){
        int sizeList = rt.getFirstPartial().size();
        double totalRetention;
        double totalFrPart = 0;
        double totalScPart = 0;

        for(int i = 0; i < sizeList; i++){
            totalFrPart = totalFrPart + rt.getFirstPartial().get(i);
            totalScPart = totalScPart + rt.getSecondPartial().get(i);
        }

        return totalRetention = totalFrPart / totalScPart * 100;
    }
}
