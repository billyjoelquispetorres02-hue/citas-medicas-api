package com.citas.service;

import org.springframework.stereotype.Service;
import com.citas.model.Cita;
import com.citas.repository.CitaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    private final CitaRepository citaRepository;

    public CitaService(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    public Cita guardarCita(Cita cita) {
        return citaRepository.save(cita);
    }

    public List<Cita> listarCitas() {
        return citaRepository.findAll();
    }

    public static class CitaBuilder {
        private Cita cita;

        public CitaBuilder() {
            cita = new Cita();
            cita.setActivo(true);
            cita.setEstado("Pendiente");
        }

        public CitaBuilder paciente(com.citas.model.Paciente paciente) {
            cita.setPaciente(paciente);
            return this;
        }

        public CitaBuilder doctor(com.citas.model.Doctor doctor) {
            cita.setDoctor(doctor);
            return this;
        }

        public CitaBuilder fecha(java.time.LocalDate fecha) {
            cita.setFecha(fecha);
            return this;
        }

        public CitaBuilder hora(java.time.LocalTime hora) {
            cita.setHora(hora);
            return this;
        }

        public CitaBuilder estado(String estado) {
            if(estado != null) cita.setEstado(estado);
            return this;
        }

        public CitaBuilder notas(String notas) {
            cita.setNotas(notas);
            return this;
        }

        public Cita build() {
            if(cita.getPaciente() == null || cita.getDoctor() == null || cita.getFecha() == null || cita.getHora() == null) {
                throw new IllegalArgumentException("Paciente, doctor, fecha y hora son obligatorios");
            }
            return cita;
        }
    }

    public Cita crear(Cita cita) {
        return citaRepository.save(cita);
    }

    public List<Cita> listar() {
        return citaRepository.findAll();
    }

    public Cita obtenerPorId(Long id) {
        Optional<Cita> cita = citaRepository.findById(id);
        if(cita.isPresent() && cita.get().isActivo()) {
            return cita.get();
        } else {
            throw new RuntimeException("Cita no encontrada o inactiva");
        }
    }

    public Cita actualizar(Long id, Cita citaData) {
        Cita cita = obtenerPorId(id);
        cita.setFecha(citaData.getFecha());
        cita.setHora(citaData.getHora());
        cita.setEstado(citaData.getEstado());
        cita.setNotas(citaData.getNotas());
        return citaRepository.save(cita);
    }

    public void eliminar(Long id) {
        Cita cita = obtenerPorId(id);
        cita.setActivo(false);
        citaRepository.save(cita);
    }
}
