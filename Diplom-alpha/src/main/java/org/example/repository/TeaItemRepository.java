package org.example.repository;

import org.example.model.TeaItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeaItemRepository extends JpaRepository<TeaItemEntity, Integer> {
    List<TeaItemEntity> findByDeletedFalse();
}
