package de.fhms.sweng.contactlist.model.Service.Address;

import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;

import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import de.fhms.sweng.contactlist.model.Services.AddressService.UpdateAddressService;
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
class UpdateAddressServiceTest {

    @Mock
    private AddressRepository addressRepository;

    @Spy
    @InjectMocks
    private UpdateAddressService addressService;

    // ====== updateAddressById ======

    @Test
    void testUpdateAddressById_Success() throws NotUpdatedExpetion, NotFoundException {
        int id = 1;
        AddressDTO dto = createAddressDTO(id);
        Address newEntity = createAddress(id);
        Address existing = new Address().setId(id);

        doReturn(newEntity).when(addressService).creatAddressEntity(dto);
        when(addressRepository.findById(id)).thenReturn(Optional.of(existing));
        doReturn(dto).when(addressService).createAddressDTO(existing);

        AddressDTO result = addressService.updateAddressById(id, dto);

        assertEquals(dto.getStreet(), result.getStreet());
        verify(addressRepository).save(existing);
    }

    @Test
    void testUpdateAddressById_NotFound() {
        int id = 1;
        AddressDTO dto = createAddressDTO(id);

        doReturn(new Address()).when(addressService).creatAddressEntity(dto);
        when(addressRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> addressService.updateAddressById(id, dto));
    }

    // ====== updateStreetById ======

    @Test
    void testUpdateStreetById_Success() throws NotUpdatedExpetion {
        int id = 1;
        Address existing = new Address().setId(id).setStreet("Altstraße");
        AddressDTO resultDTO = new AddressDTO().setId(id).setStreet("Neu");

        when(addressRepository.findById(id)).thenReturn(Optional.of(existing));
        doReturn(resultDTO).when(addressService).createAddressDTO(existing);

        AddressDTO result = addressService.updateStreetById(id, "Neu");

        assertEquals("Neu", result.getStreet());
        verify(addressRepository).save(existing);
    }

    @Test
    void testUpdateStreetById_NotFound() {
        when(addressRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> addressService.updateStreetById(1, "Teststraße"));
    }

    // ====== updateCityById ======

    @Test
    void testUpdateCityById_Success() throws NotUpdatedExpetion {
        Address a = new Address().setId(1).setCity("Old");
        AddressDTO dto = new AddressDTO().setId(1).setCity("New");

        when(addressRepository.findById(1)).thenReturn(Optional.of(a));
        doReturn(dto).when(addressService).createAddressDTO(a);

        AddressDTO result = addressService.updateCityById(1, "New");
        assertEquals("New", result.getCity());
    }

    // ====== updateStateById ======

    @Test
    void testUpdateStateById_Success() throws NotUpdatedExpetion {
        Address a = new Address().setId(1).setState("Old");
        AddressDTO dto = new AddressDTO().setId(1).setState("New");

        when(addressRepository.findById(1)).thenReturn(Optional.of(a));
        doReturn(dto).when(addressService).createAddressDTO(a);

        AddressDTO result = addressService.updateStateById(1, "New");
        assertEquals("New", result.getState());
    }

    // ====== updateZipCodeById ======

    @Test
    void testUpdateZipCodeById_Success() throws NotUpdatedExpetion {
        Address a = new Address().setId(1).setZipCode("00000");
        AddressDTO dto = new AddressDTO().setId(1).setZipCode("12345");

        when(addressRepository.findById(1)).thenReturn(Optional.of(a));
        doReturn(dto).when(addressService).createAddressDTO(a);

        AddressDTO result = addressService.updateZipCodeById(1, "12345");
        assertEquals("12345", result.getZipCode());
    }

    // ====== updateCountryById ======

    @Test
    void testUpdateCountryById_Success() throws NotUpdatedExpetion {
        Address a = new Address().setId(1).setCountry("Altland");
        AddressDTO dto = new AddressDTO().setId(1).setCountry("Neuland");

        when(addressRepository.findById(1)).thenReturn(Optional.of(a));
        doReturn(dto).when(addressService).createAddressDTO(a);

        AddressDTO result = addressService.updateCountryById(1, "Neuland");
        assertEquals("Neuland", result.getCountry());
    }

    // ========== Helper ==========

    private AddressDTO createAddressDTO(int id) {
        return new AddressDTO()
            .setId(id)
            .setStreet("Teststraße")
            .setCity("Teststadt")
            .setZipCode("12345")
            .setState("TestState")
            .setCountry("TestCountry");
    }

    private Address createAddress(int id) {
        return new Address()
            .setId(id)
            .setStreet("Teststraße")
            .setCity("Teststadt")
            .setZipCode("12345")
            .setState("TestState")
            .setCountry("TestCountry");
    }
}
