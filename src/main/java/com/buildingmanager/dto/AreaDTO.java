package com.buildingmanager.dto;

import java.math.BigDecimal;

public class AreaDTO {
    private Integer idArea;
    private BigDecimal totalArea;
    private BigDecimal grossFloorArea;
    private Integer IdBuilding;

    public Integer getIdArea() {
        return idArea;
    }

    public void setIdArea(Integer idArea) {
        this.idArea = idArea;
    }

    public BigDecimal getTotalArea() {
        return totalArea;
    }

    public void setTotalArea(BigDecimal totalArea) {
        this.totalArea = totalArea;
    }

    public BigDecimal getGrossFloorArea() {
        return grossFloorArea;
    }

    public void setGrossFloorArea(BigDecimal grossFloorArea) {
        this.grossFloorArea = grossFloorArea;
    }

    public Integer getIdBuilding() {
        return IdBuilding;
    }

    public void setIdBuilding(Integer idBuilding) {
        IdBuilding = idBuilding;
    }
}
