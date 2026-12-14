package com.razorpay.razorpay.payment.entity;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;

import com.razorpay.razorpay.common.entity.Money;
import com.razorpay.razorpay.common.exception.enums.RefundStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "refund")
public class Refund {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;

    @JoinColumn(name = "merchant_id", nullable = false)
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private UUID merchantId;

    @Column(name = "created_at", nullable = false)
    @Embedded
    private Money amount;

    @Enumerated(EnumType.STRING)
    @JoinColumn(name = "status", nullable = false)
    private String status = RefundStatus.PENDING.name();

    @Column(name = "method_details", columnDefinition = "jsonb")
    private String bankReference;

    @Column(name = "error_code")
    private String errorCode;

    @Column(name = "error_description")
    private String errorDescription;

    @JdbcTypeCode(org.hibernate.type.SqlTypes.JSON)
    @Column(name = "notes", columnDefinition = "jsonb")
    private Map<String, Object> notes;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime processedAt;

}
