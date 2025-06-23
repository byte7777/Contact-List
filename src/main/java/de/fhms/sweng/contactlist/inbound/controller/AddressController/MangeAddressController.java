package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

/**
 * REST controller for managing user addresses.
 * Provides endpoints to change, delete, and retrieve addresses for authenticated users.
 */
@RestController
@RequestMapping("/rest/address")
public class MangeAddressController {

    private static final Logger logger = LoggerFactory.getLogger(MangeAddressController.class);

    @Autowired
    private ManageAddressService mangeAddressService;
    @Autowired
    private JwtValidator jwtValidator;

    /**
     * Updates the entire address for the authenticated user.
     *
     * @param addressDTO     the new address data
     * @param Authorization  the JWT authorization header
     * @return the updated AddressDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/change/entireAddress")
    public AddressDTO changeAddress(@RequestBody AddressDTO addressDTO, @RequestHeader String Authorization) {
        logger.trace("Received request to change address for user.");
        logger.info("Empfangenes AddressDTO: {}", addressDTO);
        logger.debug("Felder: street={}, city={}, state={}, zipCode={}, country={}", 
        addressDTO.getStreet(), addressDTO.getCity(),addressDTO.getState(),addressDTO.getZipCode(),addressDTO.getCountry());
        
        int id = jwtValidator.getUserId(Authorization.substring(7));
        AddressDTO updated = mangeAddressService.updateAddressById(id, addressDTO);
        logger.trace("Address updated for user id {}: {}", id, updated);
        return updated;
    }

    /**
     * Deletes the address for the given AddressDTO.
     *
     * @param addressDTO the address to delete
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PostMapping("/delete/")
    public void deleteAddress(@RequestBody AddressDTO addressDTO) {
        logger.trace("Received request to delete address: {}", addressDTO);
        this.mangeAddressService.deleteAddress(addressDTO);
        logger.trace("Address deleted: {}", addressDTO);
    }

    /**
     * Retrieves the address for the authenticated user.
     *
     * @param Authorization the JWT authorization header
     * @return the AddressDTO for the user
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/get/")
    public AddressDTO searchAddress(@RequestHeader String Authorization) {
        logger.trace("Received request to get address for user.");
        int id = jwtValidator.getUserId(Authorization.substring(7));
        AddressDTO address = mangeAddressService.getAddressById(id);
        logger.trace("Returning address for user id {}: {}", id, address);
        return address;
    }
}