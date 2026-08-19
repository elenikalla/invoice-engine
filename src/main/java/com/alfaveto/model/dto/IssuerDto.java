package com.alfaveto.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IssuerDto {
    @JsonProperty("vatNumber")
    private String vatNumber;
    @JsonProperty("country")
    private String country = "GR";
    @JsonProperty("branch")
    private Integer branch = 0;

    // Getters and Setters
    public String getVatNumber() { return vatNumber; }
    public void setVatNumber(String vatNumber) { this.vatNumber = vatNumber; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public Integer getBranch() { return branch; }
    public void setBranch(Integer branch) { this.branch = branch; }
}

