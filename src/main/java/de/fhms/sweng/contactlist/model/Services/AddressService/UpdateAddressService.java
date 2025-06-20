package de.fhms.sweng.contactlist.model.Services.AddressService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.AddressValidationService;
import de.fhms.sweng.contactlist.outbound.AddressRepository;
import jakarta.annotation.Generated;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class UpdateAddressService {
    
     private final Logger LOGGER = LoggerFactory.getLogger(getClass());

     @Autowired
     private AddressRepository addressRepository;

     @Autowired
     private AddressValidationService addressValidationService;

    
    /**
     * Updates an existing address with the data from the given AddressDTO.
     *
     * @param id             the ID of the address to update
     * @param newAddressDTO  the new address data
     * @return the updated address as an AddressDTO
     * @throws NotUpdatedExpetion if the update fails
     * @throws NotFoundException if the address with the given ID is not found
     */
    public AddressDTO updateAddressById(int id, AddressDTO newAddressDTO)
            throws NotUpdatedExpetion, NotFoundException {

        LOGGER.trace("Attempting to update address for ID {} to {}", id, newAddressDTO);
        LOGGER.debug("Creating new Address entity from DTO: {}", newAddressDTO);

        Address newAddressEntity = creatAddressEntity(newAddressDTO);

        if (!isValidZipCode(newAddressEntity.getZipCode())) {
            throw new IllegalArgumentException("ZipCode is not valid");
        }

        boolean isValid = addressValidationService.isValid(newAddressDTO);
        if (!isValid) {
            throw new IllegalArgumentException("Address does not match ZIP code, state, city and country.");
        }

        LOGGER.info("Attempting to search Address with ID {} inside the db", id);
        Address oldadress = addressRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Address was not found"));

        LOGGER.debug("Found Address: {}", oldadress);
        oldadress
                .setId(id)
                .setCity(newAddressEntity.getCity())
                .setCountry(newAddressEntity.getCountry())
                .setState(newAddressEntity.getState())
                .setStreet(newAddressEntity.getStreet())
                .setZipCode(newAddressEntity.getZipCode());

        LOGGER.debug("Saving updated address: {}", oldadress);
        addressRepository.save(oldadress);

        return createAddressDTO(oldadress);
    }


/**
 * Updates the street of an address by ID.
 *
 * @param id         the ID of the address
 * @param newStreet  the new street name
 * @return the updated address as an AddressDTO
 * @throws NotUpdatedExpetion if the update fails
 */
public AddressDTO updateStreetById(int id, String newStreet) throws NotUpdatedExpetion {
    LOGGER.trace("Attempting to update street for address ID {} to {}", id, newStreet);

    LOGGER.info("Attempting to search Address with ID {} inside the db", id);   
    Address UpdatedAdress = addressRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Address was not found"));
    
    LOGGER.debug("Found Address: {}", UpdatedAdress);
    UpdatedAdress.setStreet(newStreet);

    LOGGER.debug("Saving updated street: {}", UpdatedAdress);
    addressRepository.save(UpdatedAdress);
    return createAddressDTO(UpdatedAdress);
}

/**
 * Updates the city of an address by ID.
 *
 * @param id       the ID of the address
 * @param newCity  the new city name
 * @return the updated address as an AddressDTO
 * @throws NotUpdatedExpetion if the update fails
 */
public AddressDTO updateCityById(int id, String newCity) throws NotUpdatedExpetion {
    LOGGER.trace("Attempting to update city for address ID {} to {}", id, newCity);
    
    LOGGER.info("Attempting to search Address with ID {} inside the db", id);   
    Address UpdatedAdress = addressRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Address was not found"));

    LOGGER.debug("Found Address: {}", UpdatedAdress);
    UpdatedAdress.setCity(newCity);

    LOGGER.debug("Saving updated city: {}", UpdatedAdress);
    addressRepository.save(UpdatedAdress);
    return createAddressDTO(UpdatedAdress);
}

/**
 * Updates the state of an address by ID.
 *
 * @param id        the ID of the address
 * @param newState  the new state
 * @return the updated address as an AddressDTO
 * @throws NotUpdatedExpetion if the update fails
 */
public AddressDTO updateStateById(int id, String newState) throws NotUpdatedExpetion {
    LOGGER.trace("Attempting to update state for address ID {} to {}", id, newState);
    
    LOGGER.info("Attempting to search Address with ID {} inside the db", id);   
    Address UpdatedAdress = addressRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Address was not found"));

    LOGGER.debug("Found Address: {}", UpdatedAdress);
    UpdatedAdress.setState(newState);

    LOGGER.debug("Saving updated state: {}", UpdatedAdress);
    addressRepository.save(UpdatedAdress);
    return createAddressDTO(UpdatedAdress);
}

/**
 * Updates the zip code of an address by ID.
 *
 * @param id          the ID of the address
 * @param newZipCode  the new zip code
 * @return the updated address as an AddressDTO
 * @throws NotUpdatedExpetion if the update fails
 */
public AddressDTO updateZipCodeById(int id, String newZipCode) throws NotUpdatedExpetion {
    LOGGER.trace("Attempting to update zipCode for address ID {} to {}", id, newZipCode);
    
    LOGGER.info("Attempting to search Address with ID {} inside the db", id);   
    Address UpdatedAdress = addressRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Address was not found"));

    LOGGER.debug("Found Address: {}", UpdatedAdress);
    UpdatedAdress.setZipCode(newZipCode);

    LOGGER.debug("Saving updated zip code: {}", UpdatedAdress);
    addressRepository.save(UpdatedAdress);
    return createAddressDTO(UpdatedAdress);
}

/**
 * Updates the country of an address by ID.
 *
 * @param id          the ID of the address
 * @param newCountry  the new country
 * @return the updated address as an AddressDTO
 * @throws NotUpdatedExpetion if the update fails
 */
public AddressDTO updateCountryById(int id, String newCountry) throws NotUpdatedExpetion {
    LOGGER.trace("Attempting to update country for address ID {} to {}", id, newCountry);
    
    LOGGER.info("Attempting to search Address with ID {} inside the db", id);   
    Address UpdatedAdress = addressRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Address was not found"));

    LOGGER.debug("Found Address: {}", UpdatedAdress);
    UpdatedAdress.setCountry(newCountry);

    LOGGER.debug("Saving updated country: {}", UpdatedAdress);
    addressRepository.save(UpdatedAdress);
    return createAddressDTO(UpdatedAdress);
}


    /**
     * Validates whether the provided zip code is consisting of exactly 5 digits. A Null Object is allowed
     *
     * @param zipCode the zip code string to validate
     * @return {@code true} if the zip code is non-null and matches exactly 5 digits, {@code false} otherwise
     */
    private static boolean isValidZipCode(String zipCode) {
    // Prüfe auf genau 5 Ziffern
    return zipCode.matches("^$|\\d{5}");
    }


      /**
     * Maps an Address entity to an AddressDTO.
     *
     * @param address The Address entity to be mapped.
     * @return The mapped AddressDTO object.
     */
    @Generated("jacoco-exclude")
    public AddressDTO createAddressDTO(Address address) {
        LOGGER.debug("Mapping Address entity to AddressDTO");
        return new AddressDTO()
            .setId(address.getId())
            .setStreet(address.getStreet())
            .setCity(address.getCity())
            .setState(address.getState())
            .setZipCode(address.getZipCode())
            .setCountry(address.getCountry());
    }

    /**
     * Maps an AddressDTO to an Address entity.
     *
     * @param addressDTO The AddressDTO to be mapped.
     * @return The mapped Address entity.
     */
    @Generated("jacoco-exclude")
    public Address creatAddressEntity(AddressDTO addressDTO) {
        LOGGER.debug("Mapping AddressDTO to Address entity");
        return new Address()
            .setId(addressDTO.getId())
            .setStreet(addressDTO.getStreet())
            .setCity(addressDTO.getCity())
            .setState(addressDTO.getState())
            .setZipCode(addressDTO.getZipCode())
            .setCountry(addressDTO.getCountry());
    }
}
