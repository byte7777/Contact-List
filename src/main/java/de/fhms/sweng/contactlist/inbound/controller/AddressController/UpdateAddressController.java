package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.UpdateAddressService;

@RestController
@RequestMapping("/rest/address/change")
public class UpdateAddressController {
    /*
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
     */
    
    @Autowired
    private UpdateAddressService addressService;
    @Autowired
    private JwtValidator jwtValidator;
    
    //TODO ADD POSTMANTEST !!
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/entireAddress")
    public AddressDTO changeAddress(@RequestBody AddressDTO addressDTO, @RequestHeader String Authorization) {
    int id = jwtValidator.getUserId(Authorization.substring(7));
        return addressService.updateAddressById(id, addressDTO);
    }


    //TODO MAYPE REMOVE ? NEVER USED
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/{id}/street/{street}")
    public AddressDTO changeAddressStreet(@PathVariable String street, @RequestHeader String Authorization) {
    int id = jwtValidator.getUserId(Authorization.substring(7));
        return addressService.updateStreetById(id, street);
    }

    //TODO MAYPE REMOVE ? NEVER USED
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/{id}/city/{city}")
    public AddressDTO changeCity(@RequestHeader String Authorization, @PathVariable String city) {
    int id = jwtValidator.getUserId(Authorization.substring(7));
        return addressService.updateCityById(id, city);
    }

    //TODO MAYPE REMOVE ? NEVER USED
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/{id}/state/{state}")
    public AddressDTO changeAddressState(@PathVariable String newState, @RequestHeader String Authorization) {
    int id = jwtValidator.getUserId(Authorization.substring(7));
    return addressService.updateStateById(id, newState);
    }

    //TODO MAYPE REMOVE ? NEVER USED
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/{id}/zipCode/{zipCode}")
    public AddressDTO changeZipCode(@RequestHeader String Authorization, @PathVariable String zipCode) {
    int id = jwtValidator.getUserId(Authorization.substring(7));
        return addressService.updateZipCodeById(id, zipCode);
    }

    //TODO MAYPE REMOVE ? NEVER USED
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/{id}/country/{country}")
    public AddressDTO changeCountry(@RequestHeader String Authorization, @PathVariable String country) {   
    int id = jwtValidator.getUserId(Authorization.substring(7));
        return addressService.updateCountryById(id, country);
    } 

}
