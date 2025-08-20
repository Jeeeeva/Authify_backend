package com.authifyapp.authify.Repository;

import com.authifyapp.authify.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long> {
    Optional<UserEntity> findByEmail(String String);

    Boolean existsByEmail(String email);


}
