package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;

@Controller
@RequestMapping("/rest/address")
public class MangeAddressController {
    
    @Autowired
    private MangeAddressController mangeAddressController;
    
    @PostMapping("/save")
    public AddressDTO saveAddress(@RequestBody AddressDTO addressDTO) {
        return mangeAddressController.saveAddress(addressDTO);
    }

    @PostMapping("/delete")
    public void deleteAddress(@RequestBody AddressDTO addressDTO) {
        this.mangeAddressController.saveAddress(addressDTO);
    }
}
