package com.example.practica2.service;

import com.example.practica2.persistence.entity.Vehicle;

import java.util.List;
import java.util.Optional;

public interface IVehicleService {
    Optional<Vehicle> getById(Long id);
    List<Vehicle> getAll();
    void save(Vehicle vehicle);
    void delete(Long id);
    Optional<Vehicle> getByLocation(String location);
    Optional<Vehicle> getByLicensePlate(String licensePlate);
}
