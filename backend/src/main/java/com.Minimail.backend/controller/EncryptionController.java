package com.Minimail.backend.controller;


import com.Minimail.backend.service.EncryptionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/security/encryption")
@CrossOrigin(origins = "http://localhost:5173")
public class EncryptionController {



    @Autowired
    private EncryptionService encryptionService;





    @PostMapping("/encrypt")
    public String encrypt(
            @RequestBody String message
    ) throws Exception {


        return encryptionService.encryptMessage(
                message
        );

    }





    @PostMapping("/decrypt")
    public String decrypt(
            @RequestBody String message
    ) throws Exception {


        return encryptionService.decryptMessage(
                message
        );

    }


}