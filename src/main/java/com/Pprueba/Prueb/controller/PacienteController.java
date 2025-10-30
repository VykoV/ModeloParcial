package com.Pprueba.Prueb.controller;

import com.Pprueba.Prueb.DTO.PacienteDto;
import com.Pprueba.Prueb.model.Paciente;
import com.Pprueba.Prueb.service.PacienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    private final PacienteService pacienteService;

    public PacienteController(PacienteService service){
        this.pacienteService = service;
    }

    @GetMapping
    public ResponseEntity<List<PacienteDto>> listarPaciente() {
        List<PacienteDto> lista = pacienteService.listarPacientes()
                .stream()
                .map(p -> new PacienteDto(p.getNombre(), p.getApellido(), p.getDni()))
                .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Paciente> crearPaciente(@RequestBody Paciente paciente) {
        return ResponseEntity.ok(pacienteService.guardarPaciente(paciente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Paciente> actualizarPaciente(@PathVariable Long id, @RequestBody Paciente paciente) {
        Paciente p = pacienteService.buscarPorId(id);
        p.setNombre(paciente.getNombre());
        p.setApellido(paciente.getApellido());
        p.setDni(paciente.getDni());
        return ResponseEntity.ok(pacienteService.guardarPaciente(p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPaciente(@PathVariable Long id) {
        pacienteService.eliminarPaciente(id);
        return ResponseEntity.ok().build();
    }
}
