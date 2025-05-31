package de.fhms.sweng.contactlist.model.Service.Address;

import de.fhms.sweng.contactlist.model.Address;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import de.fhms.sweng.contactlist.outbound.AddressRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class ManageAddressServiceTest {

    @Mock
    private AddressRepository addressRepository;
    
    @Spy
    @InjectMocks
    private ManageAddressService addressService;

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

    // ========== Helper ==========

    private AddressDTO createAddressDTO(int id) {
        AddressDTO dto = new AddressDTO();
        dto.setId(id);
        dto.setStreet("Teststr.");
        dto.setCity("Teststadt");
        dto.setZipCode("12345");
        dto.setState("Testbundesland");
        dto.setCountry("Testland");
        return dto;
    }

    private Address createAddress(int id) {
        Address addr = new Address();
        addr.setId(id);
        addr.setStreet("Teststr.");
        addr.setCity("Teststadt");
        addr.setZipCode("12345");
        addr.setState("Testbundesland");
        addr.setCountry("Testland");
        return addr;
    }
}

