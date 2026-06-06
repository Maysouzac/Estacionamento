
package com.estacionamento.model.entity;

import jakarta.persistence.*;
import lombok.*;
import com.estacionamento.model.enums.TipoVeiculo;

@Entity
@Data
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;
    private String cor;

    @Enumerated(EnumType.STRING)
    private TipoVeiculo tipo;
}
