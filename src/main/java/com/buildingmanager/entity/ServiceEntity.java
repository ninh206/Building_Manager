package com.buildingmanager.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name="SERVICESS")
public class ServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdService")
    private int IdService;
    @Column(name = "PriceDescribe")
    private String PriceDescribe;
    @Column(name = "GeneralPriceService")
    private String GeneralPriceService;
    @Column(name = "PriceCar")
    private String PriceCar;
    @Column(name = "PriceMotor")
    private String PriceMotor;
    @Column(name = "OverTimeFee")
    private String OverTimeFee;

    public int getIdService() {
        return IdService;
    }

    public void setIdService(int idService) {
        IdService = idService;
    }

    public String getPriceDescribe() {
        return PriceDescribe;
    }

    public void setPriceDescribe(String priceDescribe) {
        PriceDescribe = priceDescribe;
    }

    public String getGeneralPriceService() {
        return GeneralPriceService;
    }

    public void setGeneralPriceService(String generalPriceService) {
        GeneralPriceService = generalPriceService;
    }

    public String getPriceCar() {
        return PriceCar;
    }

    public void setPriceCar(String priceCar) {
        PriceCar = priceCar;
    }

    public String getPriceMotor() {
        return PriceMotor;
    }

    public void setPriceMotor(String priceMotor) {
        PriceMotor = priceMotor;
    }

    public String getOverTimeFee() {
        return OverTimeFee;
    }

    public void setOverTimeFee(String overTimeFee) {
        OverTimeFee = overTimeFee;
    }
}
