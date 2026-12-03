package com.buildingmanager.repository;
import com.buildingmanager.entity.WardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WardRepository extends JpaRepository<WardEntity, Integer> {
    
}
