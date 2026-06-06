package com.estacionamento.controller;

import com.estacionamento.model.entity.ParkingSpot;
import com.estacionamento.service.ParkingSpotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vagas")
@CrossOrigin(origins = "*")
public class ParkingSpotController {

    private final ParkingSpotService service;

    public ParkingSpotController(ParkingSpotService service) {
        this.service = service;
    }

    @PostMapping
    public ParkingSpot criar(@RequestBody ParkingSpot vaga) {
        return service.criar(vaga);
    }

    @GetMapping
    public List<ParkingSpot> listar() {
        return service.listar();
    }
}