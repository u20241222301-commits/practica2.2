package com.example.practica2.service.impl;

import com.example.practica2.persistence.entity.Vehicle;
import com.example.practica2.persistence.repository.VehicleRepository;
import com.example.practica2.persistence.repository.VehicleTypeRepository;
import com.example.practica2.service.IVehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService implements IVehicleService {

    @Autowired
    private VehicleRepository vehicleRepo;

    @Autowired
    private VehicleTypeRepository typeRepo;

    @Override
    public Optional<Vehicle> getById(Long id) {
        return vehicleRepo.findById(id);
    }

    @Override
    public List<Vehicle> getAll() {
        return vehicleRepo.findAll();
    }

    @Override
    public void save(Vehicle vehicle) {
        if (vehicle.getType() != null && vehicle.getType().getName() != null) {
            vehicle.setType(typeRepo.findByName(vehicle.getType().getName()));
        }
        vehicleRepo.save(vehicle);
    }

    @Override
    public void delete(Long id) {
        vehicleRepo.deleteById(id);
    }

    @Override
    public Optional<Vehicle> getByLocation(String location) {
        return vehicleRepo.findByLocation(location);
    }

    @Override
    public Optional<Vehicle> getByLicensePlate(String licensePlate) {
        return vehicleRepo.findByLicensePlate(licensePlate);
    }
}
