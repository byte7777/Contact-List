package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.GetAddressService;

@Controller
@RequestMapping("/rest/address/search")
public class GetAddressController {
    
    @Autowired
    private GetAddressService addressService;

    @GetMapping("/{id}")
    public AddressDTO searchAddress(@PathVariable int id) {
    return addressService.getAddressById(id);
    }

    //TODO weitere sachen zum suchen hinzufügen
}
