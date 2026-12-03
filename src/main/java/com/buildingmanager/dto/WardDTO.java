package com.buildingmanager.dto;

public class WardDTO {
    private Integer idWard;
    private Integer NameWard;
    private Integer IdDistrict;

    public Integer getIdDistrict() {
        return IdDistrict;
    }

    public void setIdDistrict(Integer idDistrict) {
        IdDistrict = idDistrict;
    }

    public Integer getIdWard() {
        return idWard;
    }

    public void setIdWard(Integer idWard) {
        this.idWard = idWard;
    }

    public Integer getNameWard() {
        return NameWard;
    }

    public void setNameWard(Integer nameWard) {
        NameWard = nameWard;
    }
}
