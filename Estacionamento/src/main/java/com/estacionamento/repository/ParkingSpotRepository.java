
package com.estacionamento.repository;

import com.estacionamento.model.entity.ParkingSpot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {
    Optional<ParkingSpot> findFirstByOcupadaFalse();
    List<ParkingSpot> findByOcupadaFalse();
}
