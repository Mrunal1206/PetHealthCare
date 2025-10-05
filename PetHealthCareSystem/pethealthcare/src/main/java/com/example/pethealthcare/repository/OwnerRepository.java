package com.example.pethealthcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pethealthcare.model.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Long> { }
