package com.otp1.service;


import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class Otp1Service {

    private String generatedOtp;

    @Autowired
    private JavaMailSender mailSender;

    public String generateOtp() {

        Random random = new Random();

        generatedOtp =
                String.format("%06d",
                random.nextInt(999999));

        return generatedOtp;
    }

    public void sendOtpMail(
            String toEmail,
            String otp) {

        try {

            SimpleMailMessage message =
                    new SimpleMailMessage();

            message.setFrom("akatastrainingcenter@gmail.com");

            message.setTo(toEmail);

            message.setSubject("OTP Verification");

            message.setText(
                    "Your OTP is : " + otp);

            mailSender.send(message);

            System.out.println("MAIL SENT SUCCESSFULLY");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public boolean verifyOtp(String userOtp) {

        if(generatedOtp == null) {
            return false;
        }

        return generatedOtp.equals(userOtp);
    }
}