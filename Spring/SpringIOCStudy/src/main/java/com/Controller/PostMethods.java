package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("post-methods")
public class PostMethods {

    @GetMapping("hello")
    public String Hello(){
        return "Hello World";
    }
}
