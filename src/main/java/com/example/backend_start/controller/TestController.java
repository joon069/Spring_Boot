package com.example.backend_start.controller;

import com.example.backend_start.dto.HelloResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String Hello(){
        return "정우는 검다";
    }

    // Query Parmeter (값 받아온다)
    // HelloResponse 클래스 형태로 반환
    @GetMapping("/hello")
    public HelloResponse hello2(@RequestParam String name) {
        return new HelloResponse("Hello " + name);
    }

    //PathVariable : 경로에 있는 변수다
    @GetMapping("/hello/{name}")
    public String helloPath(@PathVariable String name) {
        return "hello " + name;
    }
}
