package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.UpdateAddressService;

@Controller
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
    
    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/{id}")
    public AddressDTO changeAddress(@RequestBody AddressDTO addressDTO, @PathVariable int id) {
    return addressService.updateAddressById(id, addressDTO);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/{id}/street/{street}")
    public AddressDTO changeAddressStreet(@PathVariable String street, @PathVariable int id) {
    return addressService.updateStreetById(id, street);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/{id}/city/{city}")
    public AddressDTO changeCity(@PathVariable int id, @PathVariable String city) {
    return addressService.updateCityById(id, city);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/{id}/state/{state}")
    public AddressDTO changeAddressState(@PathVariable String newState, @PathVariable int id) {
    return addressService.updateStateById(id, newState);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/{id}/zipCode/{zipCode}")
    public AddressDTO changeZipCode(@PathVariable int id, @PathVariable String zipCode) {
    return addressService.updateZipCodeById(id, zipCode);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/{id}/country/{country}")
    public AddressDTO changeCountry(@PathVariable int id, @PathVariable String country) {   
    return addressService.updateCountryById(id, country);
    } 

}
