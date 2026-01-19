package com.example.revisionday1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Revision {
    @GetMapping
    public String hello(){
        return "This is the first line";
    }
    @GetMapping("/me")
    public String name(){
        return "Rajat Agrawal";
    }
    @GetMapping("/college")
    public String college(){
        return "GLA University";
    }
    @GetMapping("/course")
    public String course(){
        return "Btech CSE";
    }
}
