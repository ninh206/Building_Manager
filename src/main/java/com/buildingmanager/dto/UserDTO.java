package com.buildingmanager.dto;

import java.util.List;

public class UserDTO {
    private Integer idUser;
    private String nameUser;
    private String phone;
    private String email;
    private Integer idRole;
    private List<Integer> idStaffs;
    private List<Integer> idCustomers;
    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public String getNameUser() {
        return nameUser;
    }

    public void setNameUser(String nameUser) {
        this.nameUser = nameUser;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getIdRole() {
        return idRole;
    }

    public void setIdRole(Integer idRole) {
        this.idRole = idRole;
    }

    public List<Integer> getIdStaffs() {
        return idStaffs;
    }

    public void setIdStaffs(List<Integer> idStaffs) {
        this.idStaffs = idStaffs;
    }

    public List<Integer> getIdCustomers() {
        return idCustomers;
    }

    public void setIdCustomers(List<Integer> idCustomers) {
        this.idCustomers = idCustomers;
    }
}
