package com.razorpay.razorpay.merchant.service.impl;

import org.springframework.stereotype.Service;

import com.razorpay.razorpay.common.exception.enums.MerchantStatus;
import com.razorpay.razorpay.common.exception.enums.UserRole;
import com.razorpay.razorpay.merchant.dto.request.MerchantRequest;
import com.razorpay.razorpay.merchant.dto.response.MerchantResponse;
import com.razorpay.razorpay.merchant.entity.AppUser;
import com.razorpay.razorpay.merchant.entity.Merchant;
import com.razorpay.razorpay.merchant.repository.AppUserRepository;
import com.razorpay.razorpay.merchant.repository.MerchantRepository;
import com.razorpay.razorpay.merchant.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final MerchantRepository merchantRepository;
    private final AppUserRepository appUserRepository;

    @Override
    public MerchantResponse signUp(MerchantRequest request) {
        // if (request == null
        // || isBlank(request.name())
        // || isBlank(request.email())
        // || isBlank(request.contactNumber())
        // || isBlank(request.businessName())
        // || request.businessType() == null) {
        // throw new ResponseStatusException(
        // HttpStatus.BAD_REQUEST,
        // "Name, email, contact number, business name, and business type are
        // required");
        // }

        if (merchantRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Merchant with email already exist : " + request.email());
        }

        Merchant merchant = Merchant.builder()
                .businessName(request.businessName())
                .businessType(request.businessType())
                .name(request.name())
                .email(request.email())
                .status(MerchantStatus.PENDING_KYC)
                .build();

        merchant = merchantRepository.save(merchant);
        AppUser appUser = AppUser.builder()
                .email(request.email())
                .merchant(merchant)
                .passwordHash(request.password())
                .role(UserRole.ADMIN)
                .build();

        appUserRepository.save(appUser);

        return new MerchantResponse(
                merchant.getId(),
                merchant.getEmail(),
                merchant.getBusinessName(),
                merchant.getBusinessType(),
                merchant.getName(),
                merchant.getStatus());

        // Merchant merchant = Merchant.builder()
        // .name(request.name())
        // .email(request.email())
        // .contactNumber(request.contactNumber())
        // .businessName(request.businessName())
        // .businessType(request.businessType())
        // .build();

        // Merchant savedMerchant = merchantRepository.save(merchant);
        // return new MerchantResponse(
        // savedMerchant.getName(),
        // savedMerchant.getEmail(),
        // savedMerchant.getContactNumber(),
        // savedMerchant.getBusinessName(),
        // savedMerchant.getBusinessType());
        // }

        // private boolean isBlank(String value) {
        // return value == null || value.isBlank();
        // }
    }
}
