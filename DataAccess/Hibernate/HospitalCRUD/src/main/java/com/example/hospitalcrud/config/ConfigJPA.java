package com.example.hospitalcrud.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.springframework.stereotype.Component;

@Component
public class ConfigJPA {
    private EntityManagerFactory emf;

    public ConfigJPA() {
        this.emf = getEmf();
    }

    private EntityManagerFactory getEmf(){
        return Persistence.createEntityManagerFactory("Persist");
    }

    public EntityManager getEntityManager(){
        return emf.createEntityManager();
    }
}
