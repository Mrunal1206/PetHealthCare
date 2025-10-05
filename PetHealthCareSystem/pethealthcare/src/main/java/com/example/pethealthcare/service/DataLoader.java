package com.example.pethealthcare.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.pethealthcare.model.Appointment;
import com.example.pethealthcare.model.Owner;
import com.example.pethealthcare.model.Pet;
import com.example.pethealthcare.repository.AppointmentRepository;
import com.example.pethealthcare.repository.OwnerRepository;
import com.example.pethealthcare.repository.PetRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final OwnerRepository ownerRepo;
    private final PetRepository petRepo;
    private final AppointmentRepository apptRepo;

    public DataLoader(OwnerRepository ownerRepo, PetRepository petRepo, AppointmentRepository apptRepo){
        this.ownerRepo = ownerRepo;
        this.petRepo = petRepo;
        this.apptRepo = apptRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        Owner o1 = new Owner();
        o1.setName("Anita Sharma");
        o1.setPhone("9876543210");
        o1.setEmail("anita@example.com");
        o1.setAddress("Pune, India");
        ownerRepo.save(o1);

        Pet p1 = new Pet();
        p1.setName("Moti");
        p1.setSpecies("Dog");
        p1.setBreed("Labrador");
        p1.setDob(LocalDate.of(2020, 6, 1));
        p1.setGender("Male");
        p1.setOwner(o1);
        petRepo.save(p1);

        Appointment a1 = new Appointment();
        a1.setPet(p1);
        a1.setAppointmentDateTime(LocalDateTime.now().plusDays(3));
        a1.setReason("Vaccination");
        a1.setStatus("Scheduled");
        apptRepo.save(a1);
    }
}