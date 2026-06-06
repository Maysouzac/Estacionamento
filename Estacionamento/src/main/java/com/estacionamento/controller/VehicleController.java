
package com.estacionamento.controller;

import com.estacionamento.model.entity.Vehicle;
import com.estacionamento.service.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public Vehicle criar(@RequestBody Vehicle vehicle) {
        return service.salvar(vehicle);
    }

    @GetMapping
    public List<Vehicle> listar() {
        return service.listar();
    }

    @DeleteMapping
    public void limpar() {
        service.limparTudo();
    }

}
