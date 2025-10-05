package com.example.pethealthcare.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.pethealthcare.model.Appointment;
import com.example.pethealthcare.repository.AppointmentRepository;
import com.example.pethealthcare.repository.PetRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {
    private final AppointmentRepository appointmentRepo;
    private final PetRepository petRepo;
    public AppointmentController(AppointmentRepository appointmentRepo, PetRepository petRepo){
        this.appointmentRepo = appointmentRepo;
        this.petRepo = petRepo;
    }

    @GetMapping
    public String list(Model m){
        m.addAttribute("appointments", appointmentRepo.findAll());
        return "appointments/list";
    }

    @GetMapping("/new")
    public String form(Model m){
        m.addAttribute("appointment", new Appointment());
        m.addAttribute("pets", petRepo.findAll());
        return "appointments/form";
    }

    @PostMapping("/save")
    public String save(@Valid Appointment appt, BindingResult br, Model model){
        if(br.hasErrors()){
            model.addAttribute("pets", petRepo.findAll());
            return "appointments/form";
        }
        appointmentRepo.save(appt);
        return "redirect:/appointments";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model m){
        appointmentRepo.findById(id).ifPresent(a -> {
            m.addAttribute("appointment", a);
            m.addAttribute("pets", petRepo.findAll());
        });
        return "appointments/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        appointmentRepo.deleteById(id);
        return "redirect:/appointments";
    }
}
