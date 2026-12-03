package com.buildingmanager.service;
import com.buildingmanager.dto.DistrictDTO;
import java.util.List;
public interface DistrictService {
    List<DistrictDTO> findAll();
    DistrictDTO save(DistrictDTO dto);
}
