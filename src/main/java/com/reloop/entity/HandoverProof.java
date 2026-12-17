
package com.reloop.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "handover_proofs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HandoverProof {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "exchange_id",
        nullable = false,
        unique = true
    )
    private Exchange exchange;

    @Column(name = "supplier_qty", precision = 12, scale = 3)
    private BigDecimal supplierQuantity;

    @Column(name = "buyer_qty", precision = 12, scale = 3)
    private BigDecimal buyerQuantity;

    @Column(name = "proof_url", length = 500)
    private String proofUrl;

    @Column(name = "supplier_confirmed")
    @Builder.Default
    private Boolean supplierConfirmed = false;

    @Column(name = "buyer_confirmed")
    @Builder.Default
    private Boolean buyerConfirmed = false;

    @Column(name = "confirmed_at")
    private LocalDateTime confirmedAt;

    @Column(name = "discrepancy_notes", columnDefinition = "TEXT")
    private String discrepancyNotes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by")
    private User reviewedBy;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();

        if (supplierConfirmed == null) {
            supplierConfirmed = false;
        }

        if (buyerConfirmed == null) {
            buyerConfirmed = false;
        }
    }
}
