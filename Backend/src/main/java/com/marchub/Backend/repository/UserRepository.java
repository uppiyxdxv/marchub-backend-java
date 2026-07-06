package com.marchub.backend.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.marchub.backend.model.User;

// ════════════════════════════════════════════════════════════
// UserRepository — Spring Data auto-generates the implementation.
// findByEmail() works just by following the method-naming convention —
// no query code needed, equivalent to Mongoose's User.findOne({email})
// ════════════════════════════════════════════════════════════

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}