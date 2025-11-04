package com.example.practica2.controller;

import com.example.practica2.persistence.entity.Vehicle;
import com.example.practica2.service.impl.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Optional;

@Controller
@RequestMapping("/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService service;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("vehicles", service.getAll());
        return "vehicleList";
    }

    @GetMapping("/new")
    public String formNew(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        return "vehicleForm";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("vehicle") Vehicle vehicle, Errors errors, Model model) {
        if (errors.hasErrors()) return "vehicleForm";

        Optional<Vehicle> existsLocation = service.getByLocation(vehicle.getLocation());
        Optional<Vehicle> existsPlate = service.getByLicensePlate(vehicle.getLicensePlate());

        if (existsLocation.isPresent() || existsPlate.isPresent()) {
            model.addAttribute("errorMsg", "Placa o ubicación ya ocupada");
            return "vehicleForm";
        }

        service.save(vehicle);
        return "redirect:/vehicle/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/vehicle/list";
    }
}
