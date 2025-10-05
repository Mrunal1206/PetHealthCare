package com.example.pethealthcare.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pethealthcare.model.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> { }
