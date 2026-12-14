package com.razorpay.razorpay.payment.entity;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import com.razorpay.razorpay.common.entity.Money;
import com.razorpay.razorpay.common.exception.enums.PaymentMethod;
import com.razorpay.razorpay.common.exception.enums.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "order_record_id", nullable = false)
    private OrderRecord orderRecord;

    @Column(name = "merchant_id", unique = true)
    private UUID merchantId;

    @Embedded
    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private Money amount;

    @Column(name = "idempotency_key", unique = true)
    private String idempotencyKey;

    @Column(name = "status", nullable = false)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "method", nullable = false)
    private PaymentMethod method;

    @Column(name = "method_details", columnDefinition = "jsonb")
    private Map<String, Object> methodDetails;

    @Column(name = "bank_reference")
    private String bankReference;
    @Column(name = "error_code")
    private String errorCode;
    @Column(name = "error_description")
    private String errorDescription;
    @Column(name = "authorized_at")
    private LocalDateTime autorizedAt;
    @Column(name = "failed_at")
    private LocalDateTime failedAt;
    @Column(name = "refunded_at")
    private LocalDateTime refundedAt;

}
