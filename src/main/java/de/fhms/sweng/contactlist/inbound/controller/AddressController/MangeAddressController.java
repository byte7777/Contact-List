package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;

@Controller
@RequestMapping("/rest/address")
public class MangeAddressController {
    
    @Autowired
    @Lazy
    private ManageAddressService mangeAddressService;
    
    @PostMapping("/save")
    public void saveAddress(@RequestBody AddressDTO addressDTO) {
        this.mangeAddressService.saveAddress(addressDTO);
    }

    @PostMapping("/delete")
    public void deleteAddress(@RequestBody AddressDTO addressDTO) {
        this.mangeAddressService.deleteAddress(addressDTO);
    }
}
