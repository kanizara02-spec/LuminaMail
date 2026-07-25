package com.Minimail.backend.service;

import com.Minimail.backend.entity.OtpVerification;
import com.Minimail.backend.repository.OtpRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.Optional;


@Service
public class OtpService {


    private final OtpRepository otpRepository;


    public OtpService(OtpRepository otpRepository) {

        this.otpRepository = otpRepository;

    }



    public OtpVerification generateOtp(String email) {


        otpRepository.deleteByEmail(email);


        OtpVerification otpVerification =
                new OtpVerification();


        otpVerification.setEmail(email);


        otpVerification.setOtp(
                String.valueOf(
                        100000 + new Random().nextInt(900000)
                )
        );


        otpVerification.setVerified(false);


        otpVerification.setCreatedAt(
                LocalDateTime.now()
        );


        otpVerification.setExpiryTime(
                LocalDateTime.now()
                        .plusMinutes(5)
        );


        return otpRepository.save(
                otpVerification
        );

    }





    public boolean verifyOtp(
            String email,
            String otp
    ) {


        Optional<OtpVerification> verification =

                otpRepository.findByEmailAndOtp(
                        email,
                        otp
                );



        if(verification.isEmpty()) {

            return false;

        }



        OtpVerification data =
                verification.get();



        if(data.getExpiryTime()
                .isBefore(
                        LocalDateTime.now()
                )) {


            return false;

        }



        data.setVerified(true);


        otpRepository.save(data);



        return true;

    }





    public boolean isOtpVerified(String email) {


        Optional<OtpVerification> verification =

                otpRepository.findTopByEmailOrderByCreatedAtDesc(
                        email
                );


        return verification.isPresent()
                &&
                verification.get().isVerified();

    }


}