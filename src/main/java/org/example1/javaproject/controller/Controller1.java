package org.example1.javaproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller1 {

    @GetMapping("hi")
    public String hi(){
        return "hi";
    }

}
