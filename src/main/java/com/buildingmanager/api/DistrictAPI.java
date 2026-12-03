package com.buildingmanager.api;
import com.buildingmanager.dto.DistrictDTO;
import com.buildingmanager.service.DistrictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/district")
public class DistrictAPI {
    @Autowired
    private DistrictService districtService;
    @GetMapping
    public List<DistrictDTO> getAllDistricts() {
        return districtService.findAll();
    }
    @PostMapping
    public DistrictDTO createDistrict(@RequestBody DistrictDTO dto) {
        return districtService.save(dto);
    }
}
