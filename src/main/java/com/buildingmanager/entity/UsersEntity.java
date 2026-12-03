package com.buildingmanager.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "USERS")
public class UsersEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdUser")
    private int IdUser;
    @Column(name = "NameUser")
    private String NameUser;
    @Column(name = "Phone")
    private String Phone;
    @Column(name = "Email")
    private String Email;
    @ManyToOne
    @JoinColumn(name = "IdRole")
    private RolesEntity userRole;
    @ManyToMany
    @JoinTable(
            name = "ASSITANTSTAFF",
            joinColumns = @JoinColumn(name = "IdUser"),
            inverseJoinColumns = @JoinColumn(name = "IdContract")
    )
    private List<ContractEntity> staffContracts;
    @ManyToMany
    @JoinTable(
            name = "ASSITANTCUSTOMER",
            joinColumns = @JoinColumn(name = "IdStaff"),
            inverseJoinColumns = @JoinColumn(name = "IdCustomer")
    )
    private List<UsersEntity> customersListStaff;

    public int getIdUser() {
        return IdUser;
    }

    public void setIdUser(int idUser) {
        IdUser = idUser;
    }

    public String getNameUser() {
        return NameUser;
    }

    public void setNameUser(String nameUser) {
        NameUser = nameUser;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public RolesEntity getUserRole() {
        return userRole;
    }

    public void setUserRole(RolesEntity userRole) {
        this.userRole = userRole;
    }

    public List<ContractEntity> getStaffContracts() {
        return staffContracts;
    }

    public void setStaffContracts(List<ContractEntity> staffContracts) {
        this.staffContracts = staffContracts;
    }

    public List<UsersEntity> getCustomersListStaff() {
        return customersListStaff;
    }

    public void setCustomersListStaff(List<UsersEntity> customersListStaff) {
        this.customersListStaff = customersListStaff;
    }
}
