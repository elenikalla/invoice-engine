package com.alfaveto.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CounterpartDto {
    @JsonProperty("vatNumber")
    private String vatNumber;
    @JsonProperty("country")
    private String country = "GR";
    @JsonProperty("name")
    private String name;

    // Getters and Setters
    public String getVatNumber() {
        return vatNumber;
    }

    public void setVatNumber(String vatNumber) {
        this.vatNumber = vatNumber;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
