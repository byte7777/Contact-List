package de.fhms.sweng.contactlist.model.Services.AddressService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.outbound.AddressRepository;

@Service
public class UpdateAddressService {
    
     private final Logger LOGGER = LoggerFactory.getLogger(getClass());

     private AddressRepository addressRepository;
    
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
