package com.example.practica2.persistence.repository;

import com.example.practica2.persistence.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByLocation(String location);
    Optional<Vehicle> findByLicensePlate(String licensePlate);
}
