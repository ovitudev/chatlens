package com.chatlens.view;

import com.chatlens.controllers.RetentionController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/retention")
public class RetentionView {
    private final RetentionController rtController;

    public RetentionView(RetentionController rtController) {
        this.rtController = rtController;
    }

    @PostMapping("/register")
    public String registerRetention(double frPartial, double scPartial){
        rtController.registerRetention(frPartial, scPartial);
        return "redirect:/retention/register";
    }

    @GetMapping("/register")
    public double showRetention(){return rtController.calculateRetention();}
}
