package de.fhms.sweng.contactlist.outbound;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import de.fhms.sweng.contactlist.model.Address;
import jakarta.transaction.Transactional;

public interface AddressRepository extends JpaRepository<Address, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Address a SET a.street = :#{#address.street}, a.city = :#{#address.city}, a.state = :#{#address.state}, a.zipCode = :#{#address.zipCode}, a.country = :#{#address.country} WHERE a.id = :id")
    int updateAddressById(int id, Address address);

    @Modifying
    @Transactional
    @Query("UPDATE Address a SET a.street = :street WHERE a.id = :id")
    int updateStreetById(int id, String street);

    @Modifying
    @Transactional
    @Query("UPDATE Address a SET a.city = :city WHERE a.id = :id")
    int updateCityById(int id, String city);

    @Modifying
    @Transactional
    @Query("UPDATE Address a SET a.state = :state WHERE a.id = :id")
    int updateStateById(int id, String state);

    @Modifying
    @Transactional
    @Query("UPDATE Address a SET a.zipCode = :zipCode WHERE a.id = :id")
    int updateZipCodeById(int id, String zipCode);

    @Modifying
    @Transactional
    @Query("UPDATE Address a SET a.country = :country WHERE a.id = :id")
    int updateCountryById(int id, String country);
    
    
}
