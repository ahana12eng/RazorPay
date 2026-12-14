package com.razorpay.razorpay.vault.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vault_card")
public class VaultCard {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 20)
    private String lastFout;

    @Column(nullable = false, length = 20)
    private String bin;

    @Column(nullable = false)
    private byte[] encryptedPan;
    @Column(nullable = false)
    private byte[] encryptedDek;
    @Column(nullable = false, length = 20)
    private String brand;
    @Column(nullable = false, length = 2)
    private String expiryMonth;
    @Column(nullable = false, length = 2)
    private String expiryYear;
    @Column(nullable = false, length = 100)
    private String cardHolderName;

    private LocalDateTime deletedAt;

}
