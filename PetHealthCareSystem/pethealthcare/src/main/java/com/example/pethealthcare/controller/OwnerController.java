package com.example.pethealthcare.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.pethealthcare.model.Owner;
import com.example.pethealthcare.repository.OwnerRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/owners")
public class OwnerController {
    private final OwnerRepository ownerRepo;
    public OwnerController(OwnerRepository ownerRepo) { this.ownerRepo = ownerRepo; }

    @GetMapping
    public String list(Model m){
        m.addAttribute("owners", ownerRepo.findAll());
        return "owners/list";
    }

    @GetMapping("/new")
    public String createForm(Model m){
        m.addAttribute("owner", new Owner());
        return "owners/form";
    }

    @PostMapping("/save")
    public String save(@Valid Owner owner, BindingResult br){
        if(br.hasErrors()) return "owners/form";
        ownerRepo.save(owner);
        return "redirect:/owners";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model m){
        ownerRepo.findById(id).ifPresent(o -> m.addAttribute("owner", o));
        return "owners/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        ownerRepo.deleteById(id);
        return "redirect:/owners";
    }
}
