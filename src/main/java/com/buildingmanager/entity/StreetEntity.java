package com.buildingmanager.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "STREET")
public class StreetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdStreet")
    private int IdStreet;
    @Column(name = "NameStreet")
    private String NameStreet;
    @ManyToOne
    @JoinColumn(name = "IdWard")
    private WardEntity ward;

    public int getIdStreet() {
        return IdStreet;
    }

    public void setIdStreet(int idStreet) {
        IdStreet = idStreet;
    }

    public String getNameStreet() {
        return NameStreet;
    }

    public void setNameStreet(String nameStreet) {
        NameStreet = nameStreet;
    }

    public WardEntity getWard() {
        return ward;
    }

    public void setWard(WardEntity ward) {
        this.ward = ward;
    }
}
