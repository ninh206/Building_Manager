package com.buildingmanager.dto;

import java.math.BigDecimal;

public class ServiceDTO {
    private Integer idService;
    private String priceDescribe;
    private BigDecimal generalPriceService;
    private BigDecimal priceCar;
    private BigDecimal priceMoto;
    private BigDecimal priceTimeFee;

    public Integer getIdService() {
        return idService;
    }

    public void setIdService(Integer idService) {
        this.idService = idService;
    }

    public String getPriceDescribe() {
        return priceDescribe;
    }

    public void setPriceDescribe(String priceDescribe) {
        this.priceDescribe = priceDescribe;
    }

    public BigDecimal getGeneralPriceService() {
        return generalPriceService;
    }

    public void setGeneralPriceService(BigDecimal generalPriceService) {
        this.generalPriceService = generalPriceService;
    }

    public BigDecimal getPriceCar() {
        return priceCar;
    }

    public void setPriceCar(BigDecimal priceCar) {
        this.priceCar = priceCar;
    }

    public BigDecimal getPriceMoto() {
        return priceMoto;
    }

    public void setPriceMoto(BigDecimal priceMoto) {
        this.priceMoto = priceMoto;
    }

    public BigDecimal getPriceTimeFee() {
        return priceTimeFee;
    }

    public void setPriceTimeFee(BigDecimal priceTimeFee) {
        this.priceTimeFee = priceTimeFee;
    }
}
