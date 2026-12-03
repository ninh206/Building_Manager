package com.buildingmanager.service.impl;
import com.buildingmanager.dto.DistrictDTO;
import com.buildingmanager.entity.DistrictEntity;
import com.buildingmanager.repository.DistrictRepository;
import com.buildingmanager.service.DistrictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
@Service
public class DistricServiceImpl implements DistrictService {
    @Autowired
    private DistrictRepository districtRepository;
    @Override
    public List<DistrictDTO> findAll() {
        List<DistrictEntity> entities = districtRepository.findAll();
        List<DistrictDTO> result = new ArrayList<>();
        for (DistrictEntity entity : entities) {
            DistrictDTO dto = new DistrictDTO();
            dto.setIdDistrict(entity.getIdDistrict());
            dto.setNameDistrict(entity.getNameDistrict());
            result.add(dto);
        }
        return result;
    }
    @Override
    public DistrictDTO save(DistrictDTO dto) {
        DistrictEntity entity = new DistrictEntity();
        entity.setNameDistrict(entity.getNameDistrict());
        entity = districtRepository.save(entity);
        dto.setIdDistrict(entity.getIdDistrict());
        return dto;
    }
}
