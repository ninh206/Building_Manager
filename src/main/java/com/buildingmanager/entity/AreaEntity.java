package com.buildingmanager.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "AREA")
public class AreaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdArea")
    private int idArea;
    @Column(name = "TotalArea")
    private int totalArea;
    @Column(name = "GrossFloorArea")
    private int GrossFloorArea;
    @ManyToOne
    @JoinColumn(name = "IdBuilding")
    private BuildingEntity listBuilding;

    public int getIdArea() {
        return idArea;
    }

    public void setIdArea(int idArea) {
        this.idArea = idArea;
    }

    public int getTotalArea() {
        return totalArea;
    }

    public void setTotalArea(int totalArea) {
        this.totalArea = totalArea;
    }

    public int getGrossFloorArea() {
        return GrossFloorArea;
    }

    public void setGrossFloorArea(int grossFloorArea) {
        GrossFloorArea = grossFloorArea;
    }

    public BuildingEntity getListBuilding() {
        return listBuilding;
    }

    public void setListBuilding(BuildingEntity listBuilding) {
        this.listBuilding = listBuilding;
    }
}
