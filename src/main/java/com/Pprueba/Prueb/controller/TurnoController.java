package com.Pprueba.Prueb.controller;


import com.Pprueba.Prueb.model.Turno;
import com.Pprueba.Prueb.service.TurnoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turnos")
public class TurnoController {
    private final TurnoService turnoService;

    public TurnoController(TurnoService service) {
        this.turnoService = service;
    }

    @GetMapping
    public ResponseEntity<List<Turno>> listar() {
        return ResponseEntity.ok(turnoService.listarPorPaciente(null));
    }

    @PostMapping
    public ResponseEntity<Turno> crearTurno(@RequestBody Turno turno) {
        return ResponseEntity.ok(turnoService.crearTurno(turno));
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<Turno>> porPaciente(@PathVariable Long idPaciente) {
        return ResponseEntity.ok(turnoService.listarPorPaciente(idPaciente));
    }
}
