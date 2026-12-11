package com.example.hospitalcrud.ui;

import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.domain.services.CredentialService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestCredential {
    private final CredentialService credentialService;

    public RestCredential(CredentialService credentialService) {
        this.credentialService = credentialService;
    }

    @CrossOrigin(origins = "http://127.0.0.1:5500")
    @PostMapping("/login")
    public Credential login(@RequestBody Credential userCredential){
        return credentialService.login(userCredential.getUsername(), userCredential.getPassword());
    }
}
