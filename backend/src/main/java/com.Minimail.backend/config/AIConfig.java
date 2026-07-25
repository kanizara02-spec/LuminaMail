package com.Minimail.backend.config;


import org.springframework.context.annotation.Configuration;



@Configuration
public class AIConfig {



    /*
        Future AI Integration Ready

        Supported:

        - OpenAI API
        - Google Gemini API
        - LangChain

    */



    private String provider = "OPENAI";



    private String model = "gpt-4";



    public String getProvider() {

        return provider;

    }



    public String getModel() {

        return model;

    }


}