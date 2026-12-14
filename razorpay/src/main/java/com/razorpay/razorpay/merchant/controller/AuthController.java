package com.razorpay.razorpay.merchant.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.razorpay.merchant.dto.request.MerchantRequest;
import com.razorpay.razorpay.merchant.dto.response.MerchantResponse;
import com.razorpay.razorpay.merchant.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<MerchantResponse> signUp(
            @Valid @RequestBody MerchantRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.signUp(request));
    }
}