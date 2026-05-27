package com.otp1.controller;
/*tejaswini@16*/

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.otp1.service.Otp1Service;

@Controller
public class Otp1Controller {

    @Autowired
    private Otp1Service otpService;

    @GetMapping("/")
    public String home() {

        return "index";
    }

    @PostMapping("/generate")
    public String generateOtp(
            @RequestParam("email") String email,
            Model model) {

        String otp = otpService.generateOtp();

        otpService.sendOtpMail(email, otp);

        model.addAttribute(
                "message",
                "OTP Sent Successfully To " + email);

        return "verify";
    }

    @PostMapping("/verify")
    public String verifyOtp(
            @RequestParam("userOtp") String userOtp,
            Model model) {

        boolean status =
                otpService.verifyOtp(userOtp);

        if(status) {

            model.addAttribute(
                    "message",
                    "OTP Verified Successfully");

        } else {

            model.addAttribute(
                    "message",
                    "Invalid OTP");
        }

        return "verify";
    }
}