
package com.reloop.entity;

<<<<<<< HEAD
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
=======
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0

@Entity
@Table(name = "material_listings")
@Getter
@Setter
<<<<<<< HEAD
@NoArgsConstructor
@AllArgsConstructor
@Builder
=======

@NoArgsConstructor
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
public class MaterialListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

<<<<<<< HEAD
    // Supplier business profile
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id", nullable = false)
    private BusinessProfile supplier;

    // Material category
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 100)
    private MaterialCategory category;

    // Material description
    @Column(columnDefinition = "TEXT")
    private String description;

    // Material composition
    @Column(length = 255)
    private String composition;

    // Material dimensions
    @Column(length = 150)
    private String dimensions;

    // Original listed quantity
    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal quantity;

    // Remaining quantity available for reservation
    @Column(name = "available_quantity", nullable = false, precision = 12, scale = 3)
    private BigDecimal availableQuantity;

    // Unit of measurement
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private MaterialUnit unit;

    // Material condition
    @Enumerated(EnumType.STRING)
    @Column(name = "condition_grade", nullable = false, length = 30)
    private ConditionGrade condition;

    // Pickup location
    @Column(length = 255)
    private String location;

    // Existing database column: availability_date
    @Column(name = "availability_date")
    private LocalDate availableFrom;

    // Additional availability end date
    @Column(name = "available_until")
    private LocalDate availableUntil;

    // Listing status
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private ListingStatus status = ListingStatus.ACTIVE;

    // Optimistic locking to prevent conflicting quantity updates
    @Version
    @Column(nullable = false)
    private Long version;

    // Audit timestamps
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {

        LocalDateTime now = LocalDateTime.now();

        createdAt = now;
        updatedAt = now;

        if (availableQuantity == null) {
            availableQuantity = quantity;
        }

        if (status == null) {
            status = ListingStatus.ACTIVE;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
=======
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id", nullable = false)
    private BusinessProfile supplier;
    

    @Column(nullable = false, length = 100)
    private String category;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 255)
    private String composition;

    @Column(length = 150)
    private String dimensions;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal quantity;

    @Column(name = "available_quantity", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal availableQuantity;

    @Column(nullable = false, length = 30)
    private String unit;

    @Enumerated(EnumType.STRING)
    @Column(name = "condition_grade", nullable = false)
    private ConditionGrade conditionGrade;

    @Column(length = 255)
    private String location;

    @Column(name = "availability_date")
    private LocalDate availabilityDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ListingStatus status = ListingStatus.ACTIVE;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
}
