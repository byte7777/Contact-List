package de.fhms.sweng.contactlist.model.Services.AddressService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisits;
import de.fhms.sweng.contactlist.outbound.AddressRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class ManageAddressService {
    
    private final Logger LOGGER = LoggerFactory.getLogger(getClass());
    private UserRepository userRepository; // Assuming you have a UserRepository interface
    private AddressRepository addressRepository; // Assuming you have an AddressRepository interface

    /**
     * Saves the given address to the database.
     *
     * @param addressDTO The AddressDTO object containing the address details to be saved.
     * @throws IllegalArgumentException If the given AddressDTO is null.
     * @throws AlreadyExisits If the address already exists in the database.
     */
    public void saveAddress(AddressDTO addressDTO) throws IllegalArgumentException, AlreadyExisits {
        LOGGER.trace("Started saveAddress method");
        if (addressDTO == null) {
            LOGGER.error("The given AddressDTO is null");
            throw new IllegalArgumentException("Address was not found");
        }

        Address address = creatAddressEntity(addressDTO); // Mapping
        LOGGER.debug("Mapped AddressDTO to Address entity: {}", address);

        // Address can exist multiple times in the database (e.g., same household)
        addressRepository.save(address);
        LOGGER.info("Address with ID {} has been saved successfully", address.getId());
    }

    // TODO: Delete address from notifications asynchronously and communicate with other classes
    /**
     * Deletes the given address from the database by ID.
     * // TODO: Delete address from notifications asynchronously and communicate with other classes
     * @param id The ID of the address to be deleted.
     * @param addressDTO The AddressDTO object containing the address details to be deleted.
     * @throws NotFoundException If the address is not found in the database.
     */
    public void deleteAddress(AddressDTO addressDTO) throws NotFoundException {
        LOGGER.trace("Started deleteAddress method for address ID {}", addressDTO.getId());
        if (addressDTO == null) {
            LOGGER.error("The given AddressDTO is null");
            throw new IllegalArgumentException("Address was not found");
        }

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
     * Maps an Address entity to an AddressDTO.
     *
     * @param address The Address entity to be mapped.
     * @return The mapped AddressDTO object.
     */
    private AddressDTO createAddressDTO(Address address) {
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
    private Address creatAddressEntity(AddressDTO addressDTO) {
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
