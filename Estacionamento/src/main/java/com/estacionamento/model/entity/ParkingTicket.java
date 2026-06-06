
package com.estacionamento.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
public class ParkingTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataEntrada;
    private LocalDateTime dataSaida;
    private Double valor;

    @ManyToOne
    private Vehicle vehicle;

    @ManyToOne
    private ParkingSpot vaga;
}
