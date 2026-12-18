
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
@Table(name = "exchange_requests")
@Getter
@Setter
@NoArgsConstructor
<<<<<<< HEAD
@AllArgsConstructor
@Builder
=======
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
public class ExchangeRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "listing_id", nullable = false)
<<<<<<< HEAD
    private MaterialListing listing;
=======
    private MaterialListing materialListing;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

<<<<<<< HEAD
    @Column(
    	    name = "requested_qty",
    	    nullable = false,
    	    precision = 12,
    	    scale = 3
    	)
    	private BigDecimal requestedQuantity;

    @Column(columnDefinition = "TEXT")
    private String proposedTerms;

    @Column(precision = 12, scale = 3)
    private BigDecimal counterOfferQuantity;

    @Column(columnDefinition = "TEXT")
    private String supplierResponseTerms;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private RequestStatus status = RequestStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
=======
    @Column(name = "requested_qty", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal requestedQty;

    @Column(name = "proposed_terms", columnDefinition = "TEXT")
    private String proposedTerms;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExchangeRequestStatus status = ExchangeRequestStatus.PENDING;

    @Column(name = "responded_at")
    private LocalDateTime respondedAt;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;
}
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
