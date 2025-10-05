package com.example.pethealthcare.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.pethealthcare.model.Pet;
import com.example.pethealthcare.repository.OwnerRepository;
import com.example.pethealthcare.repository.PetRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/pets")
public class PetController {
    private final PetRepository petRepo;
    private final OwnerRepository ownerRepo;
    public PetController(PetRepository petRepo, OwnerRepository ownerRepo){
        this.petRepo = petRepo;
        this.ownerRepo = ownerRepo;
    }

    @GetMapping
    public String list(Model m){
        m.addAttribute("pets", petRepo.findAll());
        return "pets/list";
    }

    @GetMapping("/new")
    public String form(Model m){
        m.addAttribute("pet", new Pet());
        m.addAttribute("owners", ownerRepo.findAll());
        return "pets/form";
    }

    @PostMapping("/save")
    public String save(@Valid Pet pet, BindingResult br, Model model){
        if(br.hasErrors()){
            model.addAttribute("owners", ownerRepo.findAll());
            return "pets/form";
        }
        petRepo.save(pet);
        return "redirect:/pets";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model m){
        petRepo.findById(id).ifPresent(p -> {
            m.addAttribute("pet", p);
            m.addAttribute("owners", ownerRepo.findAll());
        });
        return "pets/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        petRepo.deleteById(id);
        return "redirect:/pets";
    }
}