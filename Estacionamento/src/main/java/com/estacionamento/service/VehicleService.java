
package com.estacionamento.service;

import com.estacionamento.model.entity.Vehicle;
import com.estacionamento.repository.ParkingTicketRepository;
import com.estacionamento.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;
    private final ParkingTicketRepository ticketRepository;

    public VehicleService(VehicleRepository repository,
                          ParkingTicketRepository ticketRepository) {
        this.repository = repository;
        this.ticketRepository = ticketRepository;
    }

    public Vehicle salvar(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    public List<Vehicle> listar() {
        return repository.findAll();
    }

    public void limparTudo() {
        ticketRepository.deleteAll();
        repository.deleteAll();
    }
}
