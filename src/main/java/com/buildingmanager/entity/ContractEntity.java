package com.buildingmanager.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "CONTRACTS")
public class ContractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdContract")
    private int IdContract;
    @Column(name = "Deposit")
    private int Deposit;
    @Column(name = "RentalPeriol")
    private int RentalPeriol;
    @Column(name = "Pay")
    private int Pay;
    @Column(name = "SignTime")
    private int SignTime;
    @ManyToOne
    @JoinColumn(name = "IdBuilding")
    private BuildingEntity contractBuilding;
    @ManyToOne
    @JoinColumn(name = "IdUser")
    private UsersEntity contractUser;

    public int getIdContract() {
        return IdContract;
    }

    public void setIdContract(int idContract) {
        IdContract = idContract;
    }

    public int getDeposit() {
        return Deposit;
    }

    public void setDeposit(int deposit) {
        Deposit = deposit;
    }

    public int getRentalPeriol() {
        return RentalPeriol;
    }

    public void setRentalPeriol(int rentalPeriol) {
        RentalPeriol = rentalPeriol;
    }

    public int getPay() {
        return Pay;
    }

    public void setPay(int pay) {
        Pay = pay;
    }

    public int getSignTime() {
        return SignTime;
    }

    public void setSignTime(int signTime) {
        SignTime = signTime;
    }

    public BuildingEntity getContractBuilding() {
        return contractBuilding;
    }

    public void setContractBuilding(BuildingEntity contractBuilding) {
        this.contractBuilding = contractBuilding;
    }

    public UsersEntity getContractUser() {
        return contractUser;
    }

    public void setContractUser(UsersEntity contractUser) {
        this.contractUser = contractUser;
    }
}
