package com.pm.authservice.repository;

import com.pm.authservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;


//Your UserRepository works without annotations because Spring Data JPA auto-scans all interfaces extending JpaRepository,
// generates an implementation proxy, and registers it as a Spring bean. That’s why UserService can inject it with no extra work.

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
}
