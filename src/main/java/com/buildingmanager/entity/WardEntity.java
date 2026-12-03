package com.buildingmanager.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "WARD")
public class WardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdWard")
    private int idWard;
    @Column(name = "NameWard")
    private String NameWard;
    @ManyToOne
    @JoinColumn(name = "IdDistrict")
    private DistrictEntity district;
    @OneToMany(mappedBy = "ward")
    private List<StreetEntity> listStreet;

    public int getIdWard() {
        return idWard;
    }

    public void setIdWard(int idWard) {
        this.idWard = idWard;
    }

    public String getNameWard() {
        return NameWard;
    }

    public void setNameWard(String nameWard) {
        NameWard = nameWard;
    }

    public DistrictEntity getDistrict() {
        return district;
    }

    public void setDistrict(DistrictEntity district) {
        this.district = district;
    }

    public List<StreetEntity> getListStreet() {
        return listStreet;
    }

    public void setListStreet(List<StreetEntity> listStreet) {
        this.listStreet = listStreet;
    }
}
