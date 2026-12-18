
package com.reloop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reloop.entity.UserRole;

@Repository
public interface UserRoleRepository
        extends JpaRepository<UserRole, Long> {
}
