package com.buildingmanager.api;
import com.buildingmanager.dto.DistrictDTO;
import com.buildingmanager.entity.DistrictEntity;
import com.buildingmanager.repository.DistrictRepository;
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
    public DistrictDTO createDistrict(@RequestBody DistrictDTO newDistrict) {
        return districtService.save(newDistrict);
    }
    @PutMapping("/{id}")
    public DistrictEntity update(@PathVariable int id, @RequestBody DistrictDTO updatedDistrict) {
        return districtService.update(id,updatedDistrict);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        districtService.deleteById(id);
        return "success";
    }
}
