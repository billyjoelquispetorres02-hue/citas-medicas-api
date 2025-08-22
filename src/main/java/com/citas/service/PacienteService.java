package com.citas.service;

import org.springframework.stereotype.Service;
import com.citas.model.Paciente;
import com.citas.repository.PacienteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public Paciente guardarPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public List<Paciente> listarPacientes() {
        return pacienteRepository.findAll();
    }

    public Paciente crear(Paciente paciente) {
        if(paciente.getNombre() == null || paciente.getDni() == null) {
            throw new IllegalArgumentException("Nombre y DNI son obligatorios");
        }
        paciente.setActivo(true);
        return pacienteRepository.save(paciente);
    }

    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    public Paciente obtenerPorId(Long id) {
        Optional<Paciente> paciente = pacienteRepository.findById(id);
        if(paciente.isPresent() && paciente.get().isActivo()) {
            return paciente.get();
        } else {
            throw new RuntimeException("Paciente no encontrado o inactivo");
        }
    }

    public Paciente actualizar(Long id, Paciente pacienteData) {
        Paciente paciente = obtenerPorId(id);
        paciente.setNombre(pacienteData.getNombre());
        paciente.setDni(pacienteData.getDni());
        paciente.setFechaNacimiento(pacienteData.getFechaNacimiento());
        paciente.setTelefono(pacienteData.getTelefono());
        paciente.setCorreo(pacienteData.getCorreo());
        return pacienteRepository.save(paciente);
    }

    public void eliminar(Long id) {
        Paciente paciente = obtenerPorId(id);
        paciente.setActivo(false);
        pacienteRepository.save(paciente);
    }
}
