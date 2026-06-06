
package com.estacionamento.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class ParkingSpot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private boolean ocupada = false;
}
