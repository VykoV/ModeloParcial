package com.Pprueba.Prueb.service;

import com.Pprueba.Prueb.exception.CrudOperacionException;
import com.Pprueba.Prueb.exception.RecursoNoEncontradoException;
import com.Pprueba.Prueb.model.Paciente;
import com.Pprueba.Prueb.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository repo){
        this.pacienteRepository = repo;
    }

    public List<Paciente> listarPacientes(){
        return pacienteRepository.findAll();
    }

    public Paciente buscarPorId(Long id){
        return pacienteRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("No se encontro el paciente"));
    }

    public Paciente guardarPaciente(Paciente paciente){
        try{
            return pacienteRepository.save(paciente);
        }catch (Exception exc){
            throw new CrudOperacionException("No se creo/actualizo al paciente");
        }
    }

    public void eliminarPaciente(Long id){
        pacienteRepository.deleteById(id);
    }

}
