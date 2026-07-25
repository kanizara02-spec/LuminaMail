package com.Minimail.backend.controller;


import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {


    @PostMapping("/register")
    public String register(){

        return "Register API Working";

    }


    @PostMapping("/login")
    public String login(){

        return "Login API Working";

    }


}