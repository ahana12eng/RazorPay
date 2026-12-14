package com.razorpay.razorpay.merchant.dto.request;

import com.razorpay.razorpay.common.exception.enums.BusinessType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record MerchantRequest(

        @NotBlank(message = "Name is required") String name,

        @NotBlank(message = "Email is required") @Email String email,

        @NotBlank(message = "Password is required") String password,

        String contactNumber,

        @NotBlank(message = "Business name is required") String businessName,

        BusinessType businessType,

        String websiteUrl

) {
}