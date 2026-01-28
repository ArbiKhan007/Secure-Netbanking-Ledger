package com.example.ledger.models;

import com.example.ledger.enums.TransactionStatus;
import com.example.ledger.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name="transactions",
        indexes = {
                @Index(
                        name="idx_txn_customer",
                        columnList = "customer_id"
                ),
                @Index(
                        name="idx_txn_sender",
                        columnList = "sender_ac_id"
                ),
                @Index(
                        name="idx_txn_receiver",
                        columnList = "receiver_ac_id"
                ),
                @Index(
                        name="idx_txn_status",
                        columnList = "status"
                ),
                @Index(
                        name="idx_txn_created_at",
                        columnList = "created_at"
                )
        }
)
public class Transaction {

    @Id
    @Column(name = "txn_id", nullable = false, updatable = false)
    private String txnId;

    @Column(name = "customer_id", nullable = false)
    private String customerId;

    @Column(name = "sender_ac_id", nullable = false)
    private String senderAccountId;

    @Column(name = "receiver_ac_id", nullable = false)
    private String receiverAccountId;

    @Column(
            name = "amount",
            nullable = false,
            precision = 19,
            scale = 2
    )
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "txn_type", nullable = false)
    private TransactionType txnType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TransactionStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
