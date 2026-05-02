package com.Test;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Component
@RestController
@RequestMapping("www.test.com")
public class HelloMethod {
    
    public TestTable test;
    @GetMapping("/helloWorld")
    public String HelloWorld(){
        System.out.println("spring is working");
        return test.HelloString();
    }
}
