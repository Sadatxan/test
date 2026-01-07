package org.example.caraplication.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "car_models")
@Data
public class CarModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

}
