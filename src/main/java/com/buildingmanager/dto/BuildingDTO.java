package com.buildingmanager.dto;
import java.util.List;
import java.math.BigDecimal;

public class BuildingDTO {
    private Integer idBuilding;
    private String nameBuilding;
    private String direction;
    private BigDecimal price;
    private Integer totalFloor;
    private String note;
    private Integer idTypeOfBuilding;
    private Integer idRank;
    private Integer idStreet;
    private List<Integer> idService;
    private List<Integer> idUsers;

    public List<Integer> getIdUsers() {
        return idUsers;
    }

    public void setIdUsers(List<Integer> idUsers) {
        this.idUsers = idUsers;
    }

    public List<Integer> getIdService() {
        return idService;
    }

    public void setIdService(List<Integer> idService) {
        this.idService = idService;
    }

    public Integer getIdBuilding() {
        return idBuilding;
    }

    public void setIdBuilding(Integer idBuilding) {
        this.idBuilding = idBuilding;
    }

    public String getNameBuilding() {
        return nameBuilding;
    }

    public void setNameBuilding(String nameBuilding) {
        this.nameBuilding = nameBuilding;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getTotalFloor() {
        return totalFloor;
    }

    public void setTotalFloor(Integer totalFloor) {
        this.totalFloor = totalFloor;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Integer getIdTypeOfBuilding() {
        return idTypeOfBuilding;
    }

    public void setIdTypeOfBuilding(Integer idTypeOfBuilding) {
        this.idTypeOfBuilding = idTypeOfBuilding;
    }

    public Integer getIdRank() {
        return idRank;
    }

    public void setIdRank(Integer idRank) {
        this.idRank = idRank;
    }

    public Integer getIdStreet() {
        return idStreet;
    }

    public void setIdStreet(Integer idStreet) {
        this.idStreet = idStreet;
    }
}
