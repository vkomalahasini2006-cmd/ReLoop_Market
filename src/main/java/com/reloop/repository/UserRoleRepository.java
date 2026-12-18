
package com.reloop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reloop.entity.UserRole;

<<<<<<< HEAD
@Repository
public interface UserRoleRepository
        extends JpaRepository<UserRole, Long> {
}
=======
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    List<UserRole> findByUser_Id(Long userId);
}
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
