package de.fhms.sweng.contactlist.outbound;
import org.springframework.data.jpa.repository.JpaRepository;

import de.fhms.sweng.contactlist.model.Address;


/**
 * Repository interface for accessing and updating {@link Address} entities in the database.
 * Provides custom update queries for individual address fields and for updating the entire address by ID.
 */
public interface AddressRepository extends JpaRepository<Address, Integer> {

    
    
}
