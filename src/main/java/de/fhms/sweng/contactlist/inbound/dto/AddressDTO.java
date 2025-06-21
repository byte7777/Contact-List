package de.fhms.sweng.contactlist.inbound.dto;

import org.aspectj.internal.lang.annotation.ajcDeclareAnnotation;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Pattern;

public class AddressDTO {
    
    
    private int id;
    private String street;
    private String city;
    private String state;

    @Pattern(regexp = "^$|\\d{5}", message = "Die Postleitzahl muss genau 5 Ziffern enthalten oder leer sein")
    private String zipCode;
    
    @Max(2)
    private String country;

   // private boolean isValid;

    public AddressDTO(String street, String city, String state, String zipCode, String country) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
    }

    public AddressDTO() {}

    // Getters and Setters

    public String getStreet() {
        return street;
    }

    public AddressDTO setStreet(String street) {
        this.street = street;
        return this;
    }

    public String getCity() {
        return city;
    }

    public AddressDTO setCity(String city) {
        this.city = city;
        return this;
    }

    public String getState() {
        return state;
    }

    public AddressDTO setState(String state) {
        this.state = state;
        return this;
    }

    public String getZipCode() {
        return zipCode;
    }

    public AddressDTO setZipCode(String zipCode) {
        this.zipCode = zipCode;
        return this;
    }

    public String getCountry() {
        return country;
    }

    public AddressDTO setCountry(String country) {
        this.country = country;
        return this;
    }

    public int getId() {
        return id;
    }

    public AddressDTO setId(int id) {
        this.id = id;
        return this;
    }
}
