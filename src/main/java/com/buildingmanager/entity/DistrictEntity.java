package com.buildingmanager.entity;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "DISTRICT")
public class DistrictEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdDistrict")
    private int IdDistrict;
    @Column(name = "NameDistrict")
    private String NameDistrict;
    @OneToMany(mappedBy = "district")
    private List<WardEntity> listWards;



    public int getIdDistrict() {
        return IdDistrict;
    }

    public void setIdDistrict(int idDistrict) {
        IdDistrict = idDistrict;
    }

    public String getNameDistrict() {
        return NameDistrict;
    }

    public void setNameDistrict(String nameDistrict) {
        NameDistrict = nameDistrict;
    }

    public List<WardEntity> getListWards() {
        return listWards;
    }

    public void setListWards(List<WardEntity> listWards) {
        this.listWards = listWards;
    }
}
