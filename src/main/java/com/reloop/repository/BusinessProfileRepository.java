
package com.reloop.repository;

import com.reloop.entity.BusinessProfile;
import com.reloop.entity.VerificationStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusinessProfileRepository
        extends JpaRepository<BusinessProfile, Long> {

    // Find a business using its Tax ID
    Optional<BusinessProfile> findByTaxId(String taxId);

    // Check whether a Tax ID is already registered
    boolean existsByTaxId(String taxId);

    // Get all businesses awaisting admin verification
    List<BusinessProfile> findByVerificationStatus(
            VerificationStatus verificationStatus
    );

    // Get all businesses belonging to a particular status
    List<BusinessProfile> findAllByVerificationStatusOrderByCreatedAtDesc(
            VerificationStatus verificationStatus
    );
}
