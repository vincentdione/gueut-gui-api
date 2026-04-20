package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;

/**
 * Command pour créer un éleveur
 */
public class CreateBreederCommand {
    private final String name;
    private final String email;
    private final String phoneNumber;
    private final String address;
    private final String specialization;
    private final String keycloakId;

    public CreateBreederCommand(String name, String email, String phoneNumber,
                               String address, String specialization, String keycloakId) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.specialization = specialization;
        this.keycloakId = keycloakId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getKeycloakId() {
        return keycloakId;
    }
}
