package com.buildingmanager.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "TYPEOFBUILDING")
public class TypeOfBuildingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdTypeOfBuilding")
    private int idTypeOfBuilding;
    @Column(name = "NameTypeOfBuilding")
    private String NameTypeOfBuilding;
    public String getNameTypeOfBuilding() {
        return NameTypeOfBuilding;
    }

    public void setNameTypeOfBuilding(String nameTypeOfBuilding) {
        NameTypeOfBuilding = nameTypeOfBuilding;
    }

    public int getIdTypeOfBuilding() {
        return idTypeOfBuilding;
    }

    public void setIdTypeOfBuilding(int idTypeOfBuilding) {
        this.idTypeOfBuilding = idTypeOfBuilding;
    }
}
