package de.fhms.sweng.contactlist.model.Services.AddressService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.ExceptionModel.*;
import de.fhms.sweng.contactlist.outbound.AddressRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class AddressService {
    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    private UserRepository userRepository; // Assuming you have a UserRepository interface
    private AddressRepository addressRepository; // Assuming you have an AddressRepository interface

    /**
     * saves the given address to the database
     * @param address
     * @throws Exception
     */
    public void saveAddress(Address address) throws Exception {
        try {
            if (address == null)  {
            LOGGER.error("The given User is null");
            throw new NotFoundException("User not Found, the User is null"); }

        //if User is already existing 
        //example.of(user) => erstellt ein Query by example ---> sucht das Objekt mit allen nicht null feldern als Filter 
        //--> Also wenn man z.B nur den Vorname hat, wird das für die Suche verwendet
        if (addressRepository.exists(Example.of(address))) throw new UserAlreadyExisits("User already exists"); //problem maybe ? => was ist wenn alles gleich ist, woran macht man dann unterschied?
        
        //save User
        addressRepository.save(address);
        LOGGER.info("User with ID {} has been saved successfully", address.getId());

        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Error occurred while saving the address: {}", e.getMessage());
            throw new Exception("Error occurred while saving the address", e);
        }
    }

    public void deleteAddress(int id) throws NotFoundException {
        LOGGER.info("Attempting to delete user with ID {}", id);

        //if given Address is not in db
        if (!userRepository.existsById(id)) throw new NotFoundException("User not Found in DB");

        //delete Adress
        //TODO delete Address from Notfications asynchron communicate with the other classes and delete the user from there as well
        addressRepository.deleteById(id);
        LOGGER.info("Successfully deleted user with ID {}", id);
    }
    
    public String getStreetById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getStreetById for address ID {}", id);
        try {
            Address address = addressRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Address not found with Id: " + id));
    
            String street = address.getStreet();
    
            LOGGER.info("GET-Request of street successful for address ID {}", id);
            return street;
    
        } catch (NotFoundException e) {
            LOGGER.error("GET-Request of street failed for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("Address does not have a street");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching street for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown error while fetching street of the Address");
        }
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
    
    



    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!


    public Address updateAddressById(int id, Address newAddress) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update address for ID {} to {}", id, newAddress);
        try {
            int changedStatus = addressRepository.updateAddressById(id, newAddress);
            if (changedStatus == 0) {
                throw new NotUpdatedExpetion("Address was not updated for Address with id: " + id);
            }
            LOGGER.info("Successfully updated address for ID {}", id);
            return addressRepository.findById(id)
                    .orElseThrow(() -> new Exception("Address with id " + id + " not found after update."));
        } catch (Exception e) {
            LOGGER.error("Failed to update address for ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }


    public Address updateStreetById(int id, String newStreet) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update street for address ID {} to {}", id, newStreet);
        try {
            int changedStatus = addressRepository.updateStreetById(id, newStreet);
            if (changedStatus == 0) {
                throw new NotUpdatedExpetion("Street was not updated for Address with id: " + id);
            }
            LOGGER.info("Successfully updated street for address ID {}", id);
            return addressRepository.findById(id)
                    .orElseThrow(() -> new Exception("Address with id " + id + " not found after update."));
        } catch (Exception e) {
            LOGGER.error("Failed to update street for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }
    
    public Address updateCityById(int id, String newCity) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update city for address ID {} to {}", id, newCity);
        try {
            int changedStatus = addressRepository.updateCityById(id, newCity);
            if (changedStatus == 0) {
                throw new NotUpdatedExpetion("City was not updated for Address with id: " + id);
            }
            LOGGER.info("Successfully updated city for address ID {}", id);
            return addressRepository.findById(id)
                    .orElseThrow(() -> new Exception("Address with id " + id + " not found after update."));
        } catch (Exception e) {
            LOGGER.error("Failed to update city for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }
    
    public Address updateStateById(int id, String newState) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update state for address ID {} to {}", id, newState);
        try {
            int changedStatus = addressRepository.updateStateById(id, newState);
            if (changedStatus == 0) {
                throw new NotUpdatedExpetion("State was not updated for Address with id: " + id);
            }
            LOGGER.info("Successfully updated state for address ID {}", id);
            return addressRepository.findById(id)
                    .orElseThrow(() -> new Exception("Address with id " + id + " not found after update."));
        } catch (Exception e) {
            LOGGER.error("Failed to update state for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }
    
    public Address updateZipCodeById(int id, String newZipCode) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update zipCode for address ID {} to {}", id, newZipCode);
        try {
            int changedStatus = addressRepository.updateZipCodeById(id, newZipCode);
            if (changedStatus == 0) {
                throw new NotUpdatedExpetion("ZipCode was not updated for Address with id: " + id);
            }
            LOGGER.info("Successfully updated zipCode for address ID {}", id);
            return addressRepository.findById(id)
                    .orElseThrow(() -> new Exception("Address with id " + id + " not found after update."));
        } catch (Exception e) {
            LOGGER.error("Failed to update zipCode for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }
    
    public Address updateCountryById(int id, String newCountry) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update country for address ID {} to {}", id, newCountry);
        try {
            int changedStatus = addressRepository.updateCountryById(id, newCountry);
            if (changedStatus == 0) {
                throw new NotUpdatedExpetion("Country was not updated for Address with id: " + id);
            }
            LOGGER.info("Successfully updated country for address ID {}", id);
            return addressRepository.findById(id)
                    .orElseThrow(() -> new Exception("Address with id " + id + " not found after update."));
        } catch (Exception e) {
            LOGGER.error("Failed to update country for address ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }
    
    
    

}
