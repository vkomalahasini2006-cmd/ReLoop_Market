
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
@Table(name = "listing_images")
@Getter
@Setter
@NoArgsConstructor
<<<<<<< HEAD
@AllArgsConstructor
@Builder
=======
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
public class ListingImage {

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

    @Column(name = "file_url", nullable = false, length = 500)
    private String fileUrl;

<<<<<<< HEAD
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
=======
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
}
