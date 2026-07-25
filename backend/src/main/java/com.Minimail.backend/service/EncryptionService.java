package com.Minimail.backend.service;


import com.Minimail.backend.security.EncryptionUtil;

import org.springframework.stereotype.Service;



@Service
public class EncryptionService {



    public String encryptMessage(
            String message
    ) throws Exception {


        return EncryptionUtil.encrypt(
                message
        );

    }





    public String decryptMessage(
            String message
    ) throws Exception {


        return EncryptionUtil.decrypt(
                message
        );

    }


}