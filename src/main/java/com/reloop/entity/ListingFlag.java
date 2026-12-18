
package com.reloop.entity;

<<<<<<< HEAD
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

=======
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
@Entity
@Table(name = "listing_flags")
@Getter
@Setter
@NoArgsConstructor
<<<<<<< HEAD
@AllArgsConstructor
@Builder
=======
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
public class ListingFlag {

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
    @JoinColumn(name = "reporter_id", nullable = false)
    private User reporter;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String reason;

    @Enumerated(EnumType.STRING)
<<<<<<< HEAD
    @Column(nullable = false, length = 30)
    @Builder.Default
    private FlagStatus status = FlagStatus.PENDING;
=======
    @Column(nullable = false)
    private ListingFlagStatus status = ListingFlagStatus.PENDING;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by")
    private User reviewedBy;

<<<<<<< HEAD
    @Column(name = "resolution_notes", columnDefinition = "TEXT")
    private String reviewNotes;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
=======
    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "resolution_notes", columnDefinition = "TEXT")
    private String resolutionNotes;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
}
