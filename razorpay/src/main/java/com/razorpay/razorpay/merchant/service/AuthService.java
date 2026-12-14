package com.razorpay.razorpay.merchant.service;

import com.razorpay.razorpay.merchant.dto.request.MerchantRequest;
import com.razorpay.razorpay.merchant.dto.response.MerchantResponse;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;

public interface AuthService {

    @Nullable
    MerchantResponse signUp(@Valid MerchantRequest request);
}
