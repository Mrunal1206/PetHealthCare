package com.example.pethealthcare.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pethealthcare.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> { }