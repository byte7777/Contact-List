package de.fhms.sweng.contactlist.model.Services.AddressService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.Exception.*;
import de.fhms.sweng.contactlist.outbound.AddressRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class GetAddressService {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());
    private AddressRepository addressRepository;

     
    public AddressDTO getAddressById(int id) throws NotFoundException {
        LOGGER.trace("Started getAdressById for address ID {}", id);
        
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            LOGGER.info("GET-Request of street successful for address ID {}", id);
            return createAddressDTO(address);
    }

   /* 
    public String getStreetById(int id) throws NotFoundException {
        LOGGER.trace("Started getStreetById for address ID {}", id);
        
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            String street = address.getStreet();
            LOGGER.info("GET-Request of street successful for address ID {}", id);
            return street;
    }
    
    public String getCityById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getCityById for address ID {}", id);
        try {
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            String city = address.getCity();
    
            LOGGER.info("GET-Request of city successful for address ID {}", id);
            return city;
    
        } catch (NotFoundException e) {
            LOGGER.error("GET-Request of city failed for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("Address does not have a city");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching city for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown error while fetching city of the Address");
        }
    }
    
    public String getStateById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getStateById for address ID {}", id);
        try {
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            String state = address.getState();
    
            LOGGER.info("GET-Request of state successful for address ID {}", id);
            return state;
    
        } catch (NotFoundException e) {
            LOGGER.error("GET-Request of state failed for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("Address does not have a state");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching state for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown error while fetching state of the Address");
        }
    }
    
    public String getZipCodeById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getZipCodeById for address ID {}", id);
        try {
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            String zipCode = address.getZipCode();
    
            LOGGER.info("GET-Request of zipCode successful for address ID {}", id);
            return zipCode;
    
        } catch (NotFoundException e) {
            LOGGER.error("GET-Request of zipCode failed for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("Address does not have a zip code");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching zip code for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown error while fetching zip code of the Address");
        }
    }
    
    public String getCountryById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getCountryById for address ID {}", id);
        try {
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            String country = address.getCountry();
    
            LOGGER.info("GET-Request of country successful for address ID {}", id);
            return country;
    
        } catch (NotFoundException e) {
            LOGGER.error("GET-Request of country failed for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("Address does not have a country");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching country for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown error while fetching country of the Address");
        }
    }
    */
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
            .setCity(addressDTO.getCity())
            .setState(addressDTO.getState())
            .setZipCode(addressDTO.getZipCode())
            .setCountry(addressDTO.getCountry());
    }
}
