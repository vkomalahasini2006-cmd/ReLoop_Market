
package com.reloop.repository;

<<<<<<< HEAD
=======
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
import com.reloop.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

<<<<<<< HEAD
    @EntityGraph(attributePaths = "roles")
    Optional<User> findByEmail(String email);
=======
    @EntityGraph(attributePaths = "userRoles")
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
>>>>>>> 270f67ee86ea9380420433d1bfd609fd27913cd0
}
