package com.razorpay.razorpay.merchant.entity;

import java.util.UUID;

import com.razorpay.razorpay.common.exception.enums.BusinessType;
import com.razorpay.razorpay.common.exception.enums.MerchantStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "merchant")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Merchant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;
    @Column(name = "email", nullable = false, length = 100, unique = true)
    private String email;
    @Column(name = "contact_number", nullable = false, length = 15)
    private String contactNumber;
    @Column(name = "business_name", nullable = false, length = 100)
    private String businessName;
    @Column(name = "business_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private BusinessType businessType;
    @Column(name = "website_url", length = 200)
    private String websiteUrl;
    @Column(name = "status", nullable = false)
    @Builder.Default
    private MerchantStatus status = MerchantStatus.PENDING_KYC;
    @Column(name = "gst_id", length = 20)
    private String gstId;
    @Column(name = "pan_id", length = 20)
    private String panId;
    @Column(name = "settlement_bank_account", length = 50)
    private String settlementBankAccount;
    @Column(name = "settlement_bank_ifsc", length = 11)
    private String settlementBankIfsc;
    @Column(name = "settlement_bank_account_holder_name", length = 100)
    private String settlementBankAccountHolderName;

}
