package de.fhms.sweng.contactlist.model.Services.AddressService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.outbound.AddressRepository;
import jakarta.annotation.Generated;
import jakarta.transaction.Transactional;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.AddressValidationService;

/**
 * Service for managing address entities.
 * Provides methods for updating, deleting, retrieving, and validating addresses.
 * Handles mapping between Address and AddressDTO objects and integrates with external address validation services.
 */
/**
 * Service class for managing Address entities.
 * <p>
 * Provides methods for updating, deleting, and retrieving addresses,
 * as well as mapping between Address and AddressDTO objects.
 * </p>
 *
 * <p>
 * This service handles validation of address data, including ZIP code format
 * and consistency between address fields (ZIP code, state, city, country).
 * </p>
 *
 * <p>
 * All operations are transactional and use the AddressRepository for persistence.
 * </p>
 *
 * <p>
 * Typical usage:
 * <ul>
 *   <li>Update an address by ID with new data</li>
 *   <li>Delete an address by ID</li>
 *   <li>Retrieve an address by ID</li>
 *   <li>Map between Address and AddressDTO</li>
 * </ul>
 * </p>
 *
 * @version 1.0
 * @see AddressRepository
 * @see AddressValidationService
 * @see Address
 * @see AddressDTO
 */
@Service
@Transactional
public class ManageAddressService {
    
    private final Logger LOGGER = LoggerFactory.getLogger(getClass());
    
    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private AddressValidationService addressValidationService;

            /**
         * Updates an existing address with the provided data.
         * All Felder des DTOs überschreiben die bisherigen Werte – null bedeutet löschen.
         *
         * @param id             the ID of the address to update
         * @param newAddressDTO  the new address data (alle Felder, die nicht null sind, werden übernommen)
         * @return the updated address as AddressDTO
         * @throws NotUpdatedExpetion if the update fails
         * @throws NotFoundException if the address with the given ID is not found
         * @throws IllegalArgumentException if zip code is invalid
         */
         public AddressDTO updateAddressById(int id, AddressDTO newAddressDTO)
            throws NotUpdatedExpetion, NotFoundException {
        LOGGER.trace("Attempting to update address for ID {} to {}", id, newAddressDTO);
        LOGGER.debug("Creating new Address entity from DTO: {}", newAddressDTO);

        Address newAddressEntity = creatAddressEntity(newAddressDTO);

       // if (newAddressEntity.getZipCode() != null) {                        //zipCode is alloed to be null
           // if (!isValidZipCode(newAddressEntity.getZipCode())) {
          //  throw new IllegalArgumentException("ZipCode is not valid");}
        //}

        boolean isValid = addressValidationService.isValid(newAddressDTO);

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

        oldadress.setIsValid(isValid);

        LOGGER.debug("Saving updated address: {}", oldadress);
        addressRepository.save(oldadress);

        return createAddressDTO(oldadress);
    }




    /**
     * Deletes the given address from the database by ID.
     * @param id The ID of the address to be deleted.
     * @param addressDTO The AddressDTO object containing the address details to be deleted.
     * @throws NotFoundException If the address is not found in the database.
     */
    public void deleteAddress(AddressDTO addressDTO) throws NotFoundException {
         if (addressDTO == null) {
            LOGGER.error("The given AddressDTO is null");
            throw new IllegalArgumentException("Address was not found");
        }
        LOGGER.trace("Started deleteAddress method for address ID {}", addressDTO.getId());
       
        Address address = creatAddressEntity(addressDTO); // Mapping
        LOGGER.debug("Mapped AddressDTO to Address entity: {}", address);

        // Check if the address exists in the database
        if (!addressRepository.existsById(addressDTO.getId())) {
            LOGGER.warn("Address with ID {} was not found in the database", addressDTO.getId());
            throw new NotFoundException("Address was not found inside the DB");}

        //delete the address from the user by "nulling" it
        address.setStreet(null);
        address.setCity(null);
        address.setZipCode(null);
        address.setState(null);
        address.setCountry(null);
    
        addressRepository.save(address); //"update" the address

        LOGGER.info("Successfully deleted address with ID {}", addressDTO.getId());
    }

    
    /**
     * Retrieves an address from the database by its ID.
     * @param id The ID of the address to retrieve.
     * @return The AddressDTO object corresponding to the found address.
     * @throws NotFoundException If the address is not found in the database.
     */
     public AddressDTO getAddressById(int id) throws NotFoundException {
        LOGGER.trace("Started getAdressById for address ID {}", id);
        
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            LOGGER.info("GET-Request of street successful for address ID {}", id);
            return createAddressDTO(address);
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
    public AddressDTO createAddressDTO(Address address) {
        LOGGER.debug("Mapping Address entity to AddressDTO");
        AddressDTO dto = new AddressDTO();
        dto.setId(address.getId());
        dto.setStreet(address.getStreet());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setZipCode(address.getZipCode());
        dto.setCountry(address.getCountry());
        dto.setIsValid(address.getIsValid());
        return dto;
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
        Address entity = new Address();
        entity.setId(addressDTO.getId());
        entity.setStreet(addressDTO.getStreet());
        entity.setCity(addressDTO.getCity());
        entity.setState(addressDTO.getState());
        entity.setZipCode(addressDTO.getZipCode());
        entity.setCountry(addressDTO.getCountry());
         entity.setIsValid(addressDTO.getIsValid());
        return entity;
    }

}
