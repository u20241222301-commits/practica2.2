package com.example.practica2.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Pattern(regexp = "[A-Z]{3}-\\d{3}", message = "La placa debe ser XXX-000")
    private String licensePlate;

    @NotNull
    @Min(0)
    @Max(24)
    private Integer entryHour;

    @Min(0)
    @Max(24)
    private Integer exitHour;

    @NotBlank
    private String location;

    @ManyToOne
    @JoinColumn(name = "vehicle_type_id")
    private VehicleType type;
}
