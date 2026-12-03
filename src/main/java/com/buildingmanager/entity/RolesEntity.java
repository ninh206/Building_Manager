package com.buildingmanager.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "ROLES")
public class RolesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdRole")
    private int idRole;
    @Column(name = "NameRole")
    private String NameRole;

    public int getIdRole() {
        return idRole;
    }

    public void setIdRole(int idRole) {
        this.idRole = idRole;
    }

    public String getNameRole() {
        return NameRole;
    }

    public void setNameRole(String nameRole) {
        NameRole = nameRole;
    }
}
