package org.example.web4.back.repository;

import org.example.web4.back.entity.PointEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PointRepository extends JpaRepository<PointEntity, Integer> {
    void deleteByUserId(int userId);

    List<PointEntity> findAllByUserId(int userId);
}

