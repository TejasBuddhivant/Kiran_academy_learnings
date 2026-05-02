package com.Test;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Component
@RestController
@RequestMapping("PostCommands")
public class PostMethods {

    @PostMapping("/form/{num1}/{num2}")
    public String Addition(@PathVariable int num1, @PathVariable int num2){
        return "Addition :"+(num1+num2);
    }
}
