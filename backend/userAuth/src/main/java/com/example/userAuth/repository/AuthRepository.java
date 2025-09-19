package com.example.userAuth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.userAuth.entity.UserEntity;

public interface AuthRepository extends JpaRepository<UserEntity, Long> {

	Optional<UserEntity> findByUserEmailOrUserPhone(String userEmail, String userPhone);

	Optional<UserEntity> findByUserEmail(String userEmail);

}
