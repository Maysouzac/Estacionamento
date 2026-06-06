package com.estacionamento.service;

import com.estacionamento.model.entity.ParkingSpot;
import com.estacionamento.model.entity.ParkingTicket;
import com.estacionamento.model.entity.Vehicle;
import com.estacionamento.repository.ParkingSpotRepository;
import com.estacionamento.repository.ParkingTicketRepository;
import com.estacionamento.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingService {

    private final ParkingTicketRepository ticketRepository;
    private final ParkingSpotRepository spotRepository;
    private final VehicleRepository vehicleRepository;

    public ParkingService(ParkingTicketRepository ticketRepository,
                          ParkingSpotRepository spotRepository,
                          VehicleRepository vehicleRepository) {
        this.ticketRepository = ticketRepository;
        this.spotRepository = spotRepository;
        this.vehicleRepository = vehicleRepository;
    }

    // ✅ ENTRADA
    public ParkingTicket entrada(Long vehicleId) {

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));

        // evita duplicidade
        ticketRepository.findByVehicleIdAndDataSaidaIsNull(vehicleId)
                .ifPresent(t -> {
                    throw new RuntimeException("Veículo já está no estacionamento");
                });

        ParkingSpot vaga = spotRepository.findFirstByOcupadaFalse()
                .orElseThrow(() -> new RuntimeException("Sem vagas disponíveis"));

        vaga.setOcupada(true);
        spotRepository.save(vaga);

        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);
        ticket.setVaga(vaga);
        ticket.setDataEntrada(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    // ✅ SAÍDA (COM NOVA REGRA DE PREÇO)
    public ParkingTicket saida(Long ticketId) {

        ParkingTicket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket não encontrado"));

        if (ticket.getDataSaida() != null) {
            throw new RuntimeException("Ticket já finalizado");
        }

        if (ticket.getVaga() == null) {
            throw new RuntimeException("Ticket sem vaga vinculada");
        }

        // define saída
        ticket.setDataSaida(LocalDateTime.now());

        // calcula duração
        Duration duracao = Duration.between(
                ticket.getDataEntrada(),
                ticket.getDataSaida()
        );

        long minutos = duracao.toMinutes();
        long horas = minutos / 60;

        if (minutos % 60 != 0) horas++; // arredondamento pra cima
        if (horas == 0) horas = 1;

        // ✅ REGRA NOVA: 20 + 5/h adicional
        double valor = 20.0;

        if (horas > 1) {
            valor += (horas - 1) * 5.0;
        }

        ticket.setValor(valor);

        // liberar vaga
        ParkingSpot vaga = ticket.getVaga();
        vaga.setOcupada(false);
        spotRepository.save(vaga);

        return ticketRepository.save(ticket);
    }

    // ✅ LISTAR ATIVOS
    public List<ParkingTicket> listarAtivos() {
        return ticketRepository.findByDataSaidaIsNull();
    }

    // ✅ HISTÓRICO
    public List<ParkingTicket> listarHistorico() {
        return ticketRepository.findAll();
    }

    // ✅ VAGAS DISPONÍVEIS
    public List<ParkingSpot> vagasDisponiveis() {
        return spotRepository.findByOcupadaFalse();
    }
}