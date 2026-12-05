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
        entity.setNameDistrict(dto.getNameDistrict());
        entity = districtRepository.save(entity);
        dto.setIdDistrict(entity.getIdDistrict());
        return dto;
    }
    @Override
    public DistrictDTO updateDistric(int id,DistrictDTO dto){
        DistrictEntity existing = districtRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Không tìm thấy quận có id là " + id));
        existing.setNameDistrict(dto.getNameDistrict());
        existing = districtRepository.save(existing);

        DistrictDTO dtoUpdate = new DistrictDTO;
        dtoUpdate.setNameDistrict(existing.getNameDistrict());
        return dtoUpdate;
    }
    @Override
    public void deleteById(int id) {
        if (districtRepository.existsById(id)) {
            throw new RuntimeException("Không tìm quận có id là " + id + "Để xóa")
        }
        districtRepository.deleteById(id);
    }
}
