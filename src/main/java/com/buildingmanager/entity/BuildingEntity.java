package com.buildingmanager.entity;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "BUILDING")
public class BuildingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdBuilding")
    private int idBuilding;
    @Column(name = "NameBuilding")
    private String NameBuilding;
    @Column(name = "Direction")
    private String Direction;
    @Column(name = "Price")
    private String Price;
    @Column(name = "TotalFloor")
    private String TotalFloor;
    @Column(name = "Note")
    private String Note;
    @ManyToOne
    @JoinColumn(name = "IdTypeOfBuilding")
    private TypeOfBuildingEntity typeOfBuilding;
    @ManyToOne
    @JoinColumn(name = "IdRank")
    private RanksEntity rank;
    @ManyToOne
    @JoinColumn(name = "IdStreet")
    private StreetEntity street;

    @ManyToMany
    @JoinTable(
            name = "BUILDINGSERVICE"
            , joinColumns = @JoinColumn(name = "IdBuilding")
            ,inverseJoinColumns = @JoinColumn(name = "IdService")
    )
    private List<ServiceEntity> listService;

    public int getIdBuilding() {
        return idBuilding;
    }

    public void setIdBuilding(int idBuilding) {
        this.idBuilding = idBuilding;
    }

    public String getNameBuilding() {
        return NameBuilding;
    }

    public void setNameBuilding(String nameBuilding) {
        NameBuilding = nameBuilding;
    }

    public String getDirection() {
        return Direction;
    }

    public void setDirection(String direction) {
        Direction = direction;
    }

    public String getPrice() {
        return Price;
    }

    public void setPrice(String price) {
        Price = price;
    }

    public String getTotalFloor() {
        return TotalFloor;
    }

    public void setTotalFloor(String totalFloor) {
        TotalFloor = totalFloor;
    }

    public String getNote() {
        return Note;
    }

    public void setNote(String note) {
        Note = note;
    }

    public TypeOfBuildingEntity getTypeOfBuilding() {
        return typeOfBuilding;
    }

    public void setTypeOfBuilding(TypeOfBuildingEntity typeOfBuilding) {
        this.typeOfBuilding = typeOfBuilding;
    }

    public RanksEntity getRank() {
        return rank;
    }

    public void setRank(RanksEntity rank) {
        this.rank = rank;
    }

    public StreetEntity getStreet() {
        return street;
    }

    public void setStreet(StreetEntity street) {
        this.street = street;
    }

    public List<ServiceEntity> getListService() {
        return listService;
    }

    public void setListService(List<ServiceEntity> listService) {
        this.listService = listService;
    }
}
