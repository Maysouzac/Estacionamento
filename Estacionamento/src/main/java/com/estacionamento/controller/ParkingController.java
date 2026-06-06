
package com.estacionamento.controller;

import com.estacionamento.model.entity.*;
import com.estacionamento.service.ParkingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/parking")
@CrossOrigin(origins = "*")
public class ParkingController {

    private final ParkingService service;

    public ParkingController(ParkingService service) {
        this.service = service;
    }

    @PostMapping("/entrada/{vehicleId}")
    public ParkingTicket entrada(@PathVariable Long vehicleId) {
        return service.entrada(vehicleId);
    }

    @PostMapping("/saida/{ticketId}")
    public ParkingTicket saida(@PathVariable Long ticketId) {
        return service.saida(ticketId);
    }

    @GetMapping("/ativos")
    public List<ParkingTicket> ativos() {
        return service.listarAtivos();
    }

    @GetMapping("/historico")
    public List<ParkingTicket> historico() {
        return service.listarHistorico();
    }

    @GetMapping("/vagas")
    public List<ParkingSpot> vagas() {
        return service.vagasDisponiveis();
    }
}
