package de.fhms.sweng.contactlist.outbound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;

@Repository
public class CustomUserRepositoryImpl implements CustomUserRepository {

    @Autowired
    private EntityManager em;

  
}