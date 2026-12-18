
package com.reloop.entity;

<<<<<<< HEAD
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

=======
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
@Entity
@Table(name = "handover_proofs")
@Getter
@Setter
@NoArgsConstructor
<<<<<<< HEAD
@AllArgsConstructor
@Builder
=======
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
public class HandoverProof {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
<<<<<<< HEAD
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
=======
    @JoinColumn(name = "exchange_id", nullable = false, unique = true)
    private Exchange exchange;

    @Column(name = "supplier_qty", precision = 12, scale = 2)
    private BigDecimal supplierQty;

    @Column(name = "buyer_qty", precision = 12, scale = 2)
    private BigDecimal buyerQty;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0

    @Column(name = "proof_url", length = 500)
    private String proofUrl;

    @Column(name = "supplier_confirmed")
<<<<<<< HEAD
    @Builder.Default
    private Boolean supplierConfirmed = false;

    @Column(name = "buyer_confirmed")
    @Builder.Default
=======
    private Boolean supplierConfirmed = false;

    @Column(name = "buyer_confirmed")
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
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
<<<<<<< HEAD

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
=======
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
}
