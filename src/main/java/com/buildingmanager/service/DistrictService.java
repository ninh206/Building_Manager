package com.buildingmanager.service;
import com.buildingmanager.dto.DistrictDTO;
import com.buildingmanager.entity.DistrictEntity;

import java.util.List;
public interface DistrictService {
    List<DistrictDTO> findAll();
    DistrictDTO save(DistrictDTO dto);
    DistrictDTO updateDistric(int id, DistrictDTO updatedDistrict);
    void deleteById(int id);
}
