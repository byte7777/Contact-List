package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/rest/address")
public class MangeAddressController {
    
    @Autowired
    private ManageAddressService mangeAddressService;
    @Autowired
    private JwtValidator jwtValidator;
    
    //TODO DELETE 
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PostMapping("/save/")
    public void saveAddress(@RequestBody AddressDTO addressDTO) {
        this.mangeAddressService.saveAddress(addressDTO);
    }

        //TODO DELETE
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PostMapping("/delete/")
    public void deleteAddress(@RequestBody AddressDTO addressDTO) {
        this.mangeAddressService.deleteAddress(addressDTO);
    }

        //das maybe umlagern von der userklasse und dann hier rein?
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/get/")
    public AddressDTO searchAddress(@RequestHeader String Authorization) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        return mangeAddressService.getAddressById(id);
    }
}
