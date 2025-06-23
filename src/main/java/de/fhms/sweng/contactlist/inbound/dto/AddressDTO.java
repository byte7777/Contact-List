package de.fhms.sweng.contactlist.inbound.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

/**
 * Data Transfer Object (DTO) representing an address.
 * <p>
 * This class is used to transfer address data between different layers of the application.
 * It includes fields for street, city, state, zip code, and country.
 * </p>
 *
 * <p>
 * Validation constraints:
 * <ul>
 *   <li>{@code zipCode}: Must be exactly 5 digits or empty.</li>
 *   <li>{@code country}: (Note: @Max(2) is present, but typically used for numeric values. Consider revising if country is a string.)</li>
 * </ul>
 * </p>
 *
 */
public class AddressDTO {

    /**
     * Unique identifier for the address.
     */
    private int id;

    /**
     * The street name.
     * Must be between 3 and 30 characters.
     */
    @Min(3)
    @Max(30)
    private String street;

    /**
     * The city name.
     * Must be between 3 and 30 characters.
     */
    @Min(3)
    @Max(30)
    private String city;

    /**
     * The state or region.
     * Must be between 3 and 30 characters.
     */
    @Min(3)
    @Max(30)
    private String state;

    /**
     * The postal code.
     * Must be exactly 5 digits or empty.
     */
    @Pattern(regexp = "^$|\\d{5}", message = "Die Postleitzahl muss genau 5 Ziffern enthalten oder leer sein")
    private String zipCode;

    /**
     * The country code or name.
     * (Note: @Max(2) is present, but typically used for numeric values. Consider revising if country is a string.)
     */
    @Max(2)
    private String country;

    /**
     * Indicates if the address is valid.
     */
    private Boolean isValid;

    /**
     * Constructs an AddressDTO with all fields.
     * @param street the street name
     * @param city the city name
     * @param state the state or region
     * @param zipCode the postal code
     * @param country the country code or name
     */
    public AddressDTO(String street, String city, String state, String zipCode, String country) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
    }

    /**
     * Default constructor.
     */
    public AddressDTO() {}

    // Getters and Setters

    /**
     * Gets the street name.
     * @return the street
     */
    public String getStreet() {
        return street;
    }

    /**
     * Sets the street name.
     * @param street the street to set
     * @return this AddressDTO instance
     */
    public AddressDTO setStreet(String street) {
        this.street = street;
        return this;
    }

    /**
     * Gets the city name.
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city name.
     * @param city the city to set
     * @return this AddressDTO instance
     */
    public AddressDTO setCity(String city) {
        this.city = city;
        return this;
    }

    /**
     * Gets the state or region.
     * @return the state
     */
    public String getState() {
        return state;
    }

    /**
     * Sets the state or region.
     * @param state the state to set
     * @return this AddressDTO instance
     */
    public AddressDTO setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * Gets the postal code.
     * @return the zip code
     */
    public String getZipCode() {
        return zipCode;
    }

    /**
     * Sets the postal code.
     * @param zipCode the zip code to set
     * @return this AddressDTO instance
     */
    public AddressDTO setZipCode(String zipCode) {
        this.zipCode = zipCode;
        return this;
    }

    /**
     * Gets the country code or name.
     * @return the country
     */
    public String getCountry() {
        return country;
    }

    /**
     * Sets the country code or name.
     * @param country the country to set
     * @return this AddressDTO instance
     */
    public AddressDTO setCountry(String country) {
        this.country = country;
        return this;
    }

    /**
     * Gets the unique identifier for the address.
     * @return the address ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier for the address.
     * @param id the address ID to set
     * @return this AddressDTO instance
     */
    public AddressDTO setId(int id) {
        this.id = id;
        return this;
    }

    /**
     * Gets the validity flag for the address.
     * @return true if the address is valid, false otherwise
     */
    public Boolean getIsValid() {
        return isValid;
    }

    /**
     * Sets the validity flag for the address.
     * @param isValid true if the address is valid, false otherwise
     */
    public AddressDTO setIsValid(Boolean isValid) {
        this.isValid = isValid;
        return this;
    }

}