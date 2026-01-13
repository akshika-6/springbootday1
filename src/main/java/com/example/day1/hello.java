package com.example.day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {
    @GetMapping("/")
    public String greet(){
        return "Hello! Nice to meet you";
    }
    @GetMapping("/about")
    public String about(){
        return "This is Akshika.";
    }
    @GetMapping("/more")
    public String more(){
        return "This is page has more information.";
    }
}
