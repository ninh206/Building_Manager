package com.buildingmanager.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "RANKS")
public class RanksEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdRank")
    private int idRank;
    @Column(name = "NameRank")
    private String NameRank;

    public String getNameRank() {
        return NameRank;
    }

    public void setNameRank(String nameRank) {
        NameRank = nameRank;
    }

    public int getIdRank() {
        return idRank;
    }

    public void setIdRank(int idRank) {
        this.idRank = idRank;
    }
}
