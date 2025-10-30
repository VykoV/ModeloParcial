package com.Pprueba.Prueb.service;

import com.Pprueba.Prueb.exception.CrudOperacionException;
import com.Pprueba.Prueb.model.Turno;
import com.Pprueba.Prueb.repository.PacienteRepository;
import com.Pprueba.Prueb.repository.TurnoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TurnoService {
    private final TurnoRepository turnoRepository;
    private final PacienteRepository pacienteRepository;

    public TurnoService(TurnoRepository turnoRepository, PacienteRepository pacienteRepository) {
        this.turnoRepository = turnoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    public Turno crearTurno(Turno tur) {
        if (turnoRepository.existsByTipoAndFecha(tur.getTipo(), tur.getFecha())) {
            throw new CrudOperacionException("Turno ya ocupado para ese profesional y fecha");
        }
        return turnoRepository.save(tur);
    }

    public List<Turno> listarPorPaciente(Long idPaciente) {
        return turnoRepository.findByPacienteId(idPaciente);
    }
}
