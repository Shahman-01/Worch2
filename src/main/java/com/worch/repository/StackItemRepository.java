package com.worch.repository;

import com.worch.model.entity.StackItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StackItemRepository extends JpaRepository<StackItem, UUID> {

    @Query("select coalesce(max(si.position), 0) from StackItem si where si.stack.id = :stackId")
    int findMaxPositionByStackId(@Param("stackId") UUID stackId);

    Optional<StackItem> findByStackIdAndChoiceId(UUID stackId, UUID choiceId);
}
