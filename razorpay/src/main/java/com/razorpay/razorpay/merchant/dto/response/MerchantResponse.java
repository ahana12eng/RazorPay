package com.razorpay.razorpay.merchant.dto.response;

import java.util.UUID;

import com.razorpay.razorpay.common.exception.enums.BusinessType;
import com.razorpay.razorpay.common.exception.enums.MerchantStatus;

public record MerchantResponse(
                UUID id,
                String email,
                String businessName,
                BusinessType businessType,
                String name,
                MerchantStatus status) {
}