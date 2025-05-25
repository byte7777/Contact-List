package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@Controller
@RequestMapping("/rest/address")
public class MangeAddressController {
    
    @Autowired
    private ManageAddressService mangeAddressService;
    
    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PostMapping("/save/{id}")
    public void saveAddress(@RequestBody AddressDTO addressDTO, @PathVariable int id) {
        this.mangeAddressService.saveAddress(addressDTO);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PostMapping("/delete/{id}")
    public void deleteAddress(@RequestBody AddressDTO addressDTO, @PathVariable int id) {
        this.mangeAddressService.deleteAddress(addressDTO);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @GetMapping("/get/{id}")
    public AddressDTO searchAddress(@PathVariable int id) {
        return mangeAddressService.getAddressById(id);
    }
}
