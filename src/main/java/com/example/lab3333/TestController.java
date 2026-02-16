package com.example.lab3333;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @RequestMapping("/test")
    @GetMapping()
    public String test1(@RequestParam String n){


        return("Test successful " + n.charAt(0));
    }
}
