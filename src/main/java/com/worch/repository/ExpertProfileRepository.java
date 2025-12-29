package com.worch.repository;

import com.worch.model.entity.ExpertProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ExpertProfileRepository extends JpaRepository<ExpertProfile, UUID> {

}
