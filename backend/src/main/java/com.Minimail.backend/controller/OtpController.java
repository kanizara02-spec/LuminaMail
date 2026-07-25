package com.Minimail.backend.controller;


import com.Minimail.backend.entity.OtpVerification;
import com.Minimail.backend.service.OtpService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/otp")
@CrossOrigin(origins = "http://localhost:5173")
public class OtpController {



    @Autowired
    private OtpService otpService;





    @PostMapping("/generate")
    public OtpVerification generateOtp(
            @RequestParam String email
    ) {


        return otpService.generateOtp(email);

    }





    @PostMapping("/verify")
    public String verifyOtp(
            @RequestParam String email,
            @RequestParam String otp
    ) {


        boolean verified =
                otpService.verifyOtp(
                        email,
                        otp
                );



        if(verified) {

            return "OTP VERIFIED";

        }


        return "INVALID OTP";

    }


}