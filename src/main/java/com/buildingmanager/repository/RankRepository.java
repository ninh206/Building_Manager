package com.buildingmanager.repository;
import com.buildingmanager.entity.RanksEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RankRepository extends JpaRepository<RanksEntity, Integer> {

}
