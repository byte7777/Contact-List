package de.fhms.sweng.contactlist.model.Service.Address;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.AddressValidationService;
import de.fhms.sweng.contactlist.outbound.AddressRepository;


@ExtendWith(MockitoExtension.class)
@SpringBootTest
class ManageAddressServiceTest {

    @Mock
    private AddressRepository addressRepository;
    
    @Spy
    @InjectMocks
    private ManageAddressService addressService;

    @Mock
    private AddressValidationService addressValidationService;


    // ========== saveAddress ==========

    @Test
    void testSaveAddress_Success() throws AlreadyExisitsException {
        AddressDTO dto = createAddressDTO(1);
        Address entity = createAddress(1);


        // simulate mapping
        doReturn(entity).when(addressService).creatAddressEntity(dto);
        doReturn(dto).when(addressService).createAddressDTO(entity);


        when(addressRepository.save(any())).thenReturn(entity);

        assertDoesNotThrow(() -> addressService.saveAddress(dto));
        verify(addressRepository).save(entity);
    }

    @Test
    void testSaveAddress_NullDTO_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                addressService.saveAddress(null)
        );
    }

    // ========== deleteAddress ==========

    @Test
    void testDeleteAddress_Success() throws NotFoundException {
        AddressDTO dto = createAddressDTO(1);
        Address entity = createAddress(1);



        doReturn(entity).when(addressService).creatAddressEntity(dto);
        when(addressRepository.existsById(1)).thenReturn(true);
        when(addressRepository.save(any())).thenReturn(entity);

        addressService.deleteAddress(dto);

        verify(addressRepository).save(argThat(saved -> 
                saved.getStreet() == null &&
                saved.getCity() == null &&
                saved.getZipCode() == null &&
                saved.getState() == null &&
                saved.getCountry() == null));
    }

    @Test
    void testDeleteAddress_NotExists_ThrowsNotFoundException() {
        AddressDTO dto = createAddressDTO(1);
        doReturn(new Address()).when(addressService).creatAddressEntity(dto);
        when(addressRepository.existsById(1)).thenReturn(false);


        assertThrows(NotFoundException.class, () -> addressService.deleteAddress(dto));
    }

    @Test
    void testDeleteAddress_NullDTO_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> addressService.deleteAddress(null));
    }

    // ========== getAddressById ==========

    @Test
    void testGetAddressById_Success() throws NotFoundException {
        Address entity = createAddress(1);
        AddressDTO dto = createAddressDTO(1);


        when(addressRepository.findById(1)).thenReturn(Optional.of(entity));
        doReturn(dto).when(addressService).createAddressDTO(entity);

        AddressDTO result = addressService.getAddressById(1);
        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    @Test
    void testGetAddressById_NotFound() {
        when(addressRepository.findById(1)).thenReturn(Optional.empty());


        assertThrows(NotFoundException.class, () -> addressService.getAddressById(1));
    }

    // ========== DTO <--> Entity ==========
    
  @Test
void testCreateAddressDTO() {
    Address address = new Address()
        .setId(1)
        .setStreet("Königstraße 1")
        .setCity("Stuttgart")
        .setState("Baden-Württemberg")
        .setZipCode("70173")
        .setCountry("de"); // für Zippopotam.us = "de"

    AddressDTO dto = addressService.createAddressDTO(address);

    assertNotNull(dto);
    assertEquals(1, dto.getId());
    assertEquals("Königstraße 1", dto.getStreet());
    assertEquals("Stuttgart", dto.getCity());
    assertEquals("Baden-Württemberg", dto.getState());
    assertEquals("70173", dto.getZipCode());
    assertEquals("de", dto.getCountry());
}


    @Test
void testCreatAddressEntity() {
    AddressDTO dto = new AddressDTO()
        .setId(2)
        .setStreet("Stephansplatz 1")
        .setCity("Wien")
        .setState("Wien")
        .setZipCode("1010")
        .setCountry("at"); // für Zippopotam.us = "at"

    Address entity = addressService.creatAddressEntity(dto);

    assertNotNull(entity);
    assertEquals(2, entity.getId());
    assertEquals("Stephansplatz 1", entity.getStreet());
    assertEquals("Wien", entity.getCity());
    assertEquals("Wien", entity.getState());
    assertEquals("1010", entity.getZipCode());
    assertEquals("at", entity.getCountry());
}




    // ========== Helper ==========

 private AddressDTO createAddressDTO(int id) {
    return new AddressDTO()
        .setId(id)
        .setStreet("Königstraße 1")
        .setCity("Stuttgart")
        .setZipCode("70173")
        .setState("Baden-Württemberg")
        .setCountry("de");
}

private Address createAddress(int id) {
    return new Address()
        .setId(id)
        .setStreet("Königstraße 1")
        .setCity("Stuttgart")
        .setZipCode("70173")
        .setState("Baden-Württemberg")
        .setCountry("de");
}

}

