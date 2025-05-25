package de.fhms.sweng.contactlist.inbound.controller.AddressController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.model.Services.AddressService.GetAddressService;

@Controller
@RequestMapping("/rest/address/search")
public class GetAddressController {
    
    @Autowired
    private GetAddressService addressService;
    
    //TODO weitere sachen zum suchen hinzufügen     //MAYBE DEAD CODE 

}
