package com.example.Spring_Security.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController
{
    @GetMapping("hello")
    public String greet(HttpServletRequest request) //Only for learning purpose
    {
        return "Hello World" + request.getSession().getId();    //only to get the session id
    }

    @GetMapping("About")
    public String about(HttpServletRequest request)
    {
        return "Telusko" + request.getSession().getId();
    }


}
