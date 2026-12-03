package com.buildingmanager.repository;
import com.buildingmanager.entity.StreetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StreetRepository extends JpaRepository<StreetEntity, Integer> {
    
}
