package com.estacionamento.service;

import com.estacionamento.model.entity.ParkingSpot;
import com.estacionamento.repository.ParkingSpotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingSpotService {

    private final ParkingSpotRepository repository;

    public ParkingSpotService(ParkingSpotRepository repository) {
        this.repository = repository;
    }

    public ParkingSpot criar(ParkingSpot vaga) {
        vaga.setOcupada(false); // sempre começa livre
        return repository.save(vaga);
    }

    public List<ParkingSpot> listar() {
        return repository.findAll();
    }
}