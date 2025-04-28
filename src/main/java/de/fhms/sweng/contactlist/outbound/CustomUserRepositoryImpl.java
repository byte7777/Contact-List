package de.fhms.sweng.contactlist.outbound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import de.fhms.sweng.contactlist.model.User;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class CustomUserRepositoryImpl implements CustomUserRepository {

    @Autowired
    private EntityManager em;

    //TODO maybe ?
}