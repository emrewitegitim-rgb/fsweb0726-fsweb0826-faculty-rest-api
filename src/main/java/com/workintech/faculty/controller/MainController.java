package com.workintech.faculty.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/welcome")
    public String welcomeMessage(){
        return "Server up and running..:";
    }
}
