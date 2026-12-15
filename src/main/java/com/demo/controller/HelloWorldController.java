package com.demo.controller;

@RestController
public class HelloWorldController {
  
    @GetMapping("/message")
    public String getMessage() {

        return "Hello! Application deployed successfully using Jenkins and Docker.";

    }
}
