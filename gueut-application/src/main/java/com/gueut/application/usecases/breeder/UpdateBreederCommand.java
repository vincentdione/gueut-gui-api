package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;

/**
 * Command pour mettre à jour un éleveur
 */
public class UpdateBreederCommand {
    private final String breederId;
    private final String name;
    private final String email;
    private final String phoneNumber;
    private final String address;
    private final String specialization;

    public UpdateBreederCommand(String breederId, String name, String email,
                               String phoneNumber, String address, String specialization) {
        this.breederId = breederId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.specialization = specialization;
    }

    public String getBreederId() {
        return breederId;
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
}
