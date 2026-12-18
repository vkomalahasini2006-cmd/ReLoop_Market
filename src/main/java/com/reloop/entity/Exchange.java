<<<<<<< HEAD
package com.reloop.entity;

import jakarta.persistence.*;
import lombok.*;
=======

package com.reloop.entity;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0

import java.math.BigDecimal;
import java.time.LocalDateTime;

<<<<<<< HEAD
=======
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
@Entity
@Table(name = "exchanges")
@Getter
@Setter
@NoArgsConstructor
<<<<<<< HEAD
@AllArgsConstructor
@Builder
=======
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
public class Exchange {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
<<<<<<< HEAD
    @JoinColumn(
        name = "request_id",
        nullable = false,
        unique = true
    )
    private ExchangeRequest request;

    @Column(name = "agreed_qty", nullable = false, precision = 12, scale = 3)
    private BigDecimal agreedQuantity;

    @Column
    private LocalDateTime pickupSlot;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private ExchangeStatus status = ExchangeStatus.ACCEPTED;

    @Column
    private LocalDateTime scheduledAt;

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
=======
    @JoinColumn(name = "request_id", nullable = false, unique = true)
    private ExchangeRequest exchangeRequest;

    @Column(name = "agreed_qty", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal agreedQty;

    @Column(name = "pickup_slot")
    private LocalDateTime pickupSlot;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExchangeStatus status = ExchangeStatus.SCHEDULED;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "cancelled_at")
    private LocalDateTime cancelledAt;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
}
