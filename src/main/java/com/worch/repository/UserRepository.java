package com.worch.repository;

import com.worch.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, UUID> {


    Optional<User> findByPhone(String phone);
    boolean existsByPhone(String phone);


}
