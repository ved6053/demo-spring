package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("hello")
    String helloWord(){
        return "hello-world";
    }
    @GetMapping("test")
    String testhelloWord(){
        return "test-hello-world";
    }

}
