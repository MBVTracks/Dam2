package com.example.hospitalcrud.domain.services;

import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.repositories.dao.CredentialRepository;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
public class CredentialService {
    @Getter
    private final Credential currentUser = null;
    private final CredentialRepository credentialRepository;

    public CredentialService(CredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;
    }

    public Credential login(Credential credential){
        return credentialRepository.getUser(credential);
    }

    public void save(Credential credential) {
        credentialRepository.save(credential);
    }
}
