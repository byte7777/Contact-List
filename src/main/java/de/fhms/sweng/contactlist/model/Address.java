package de.fhms.sweng.contactlist.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

/**
 * Entity representing a postal address.
 * Contains fields for street, city, state, zip code, and country.
 * Used for mapping address information to users in the database.
 */
/**
 * Represents a physical address associated with a user.
 * <p>
 * This entity contains information such as street, city, state, zip code, country,
 * and a validity flag. It is mapped to a database table and is associated with a
 * {@link User} entity in a one-to-one relationship.
 * </p>
 *
 * <p>
 * Example usage:
 * <pre>
 *     Address address = new Address("Main St", "Springfield", "IL", "62704", "USA")
 *         .setIsValid(true);
 * </pre>
 * </p>
 *
 * @author (your name)
 * @since 1.0
 */
@Entity
public class Address {

    @OneToOne(mappedBy = "address", cascade = CascadeType.ALL)
    private User user;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private Boolean isValid;

    /**
     * get for isValid 
     */
    public Boolean getIsValid() {
        return isValid;
    }

    /**
     * setter for isValid
     */
    public Address setIsValid(Boolean isValid) {
        this.isValid = isValid;
        return this;
    }

    /**
     * Constructs an Address with all fields.
     *
     * @param street  the street name
     * @param city    the city name
     * @param state   the state or region
     * @param zipCode the postal code
     * @param country the country name
     */
    public Address(String street, String city, String state, String zipCode, String country) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
    }

    /**
     * Default constructor.
     */
    public Address() {}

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
     * @return this Address instance
     */
    public Address setStreet(String street) {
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
     * @return this Address instance
     */
    public Address setCity(String city) {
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
     * @return this Address instance
     */
    public Address setState(String state) {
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
     * @return this Address instance
     */
    public Address setZipCode(String zipCode) {
        this.zipCode = zipCode;
        return this;
    }

    /**
     * Gets the country name.
     * @return the country
     */
    public String getCountry() {
        return country;
    }

    /**
     * Sets the country name.
     * @param country the country to set
     * @return this Address instance
     */
    public Address setCountry(String country) {
        this.country = country;
        return this;
    }

    /**
     * Gets the unique identifier of the address.
     * @return the address ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the address.
     * @param id the address ID to set
     * @return this Address instance
     */
    public Address setId(int id) {
        this.id = id;
        return this;
    }

    @Override
    public String toString() {
        return "Address{" +
                "street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zipCode='" + zipCode + '\'' +
                ", country='" + country + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Address address = (Address) obj;
        return id == address.id;
    }

}