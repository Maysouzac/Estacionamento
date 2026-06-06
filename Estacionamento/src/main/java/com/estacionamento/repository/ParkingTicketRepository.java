
package com.estacionamento.repository;

import com.estacionamento.model.entity.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    List<ParkingTicket> findByDataSaidaIsNull();
    Optional<ParkingTicket> findByVehicleIdAndDataSaidaIsNull(Long vehicleId);
}
