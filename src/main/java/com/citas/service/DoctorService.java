package com.citas.service;

import org.springframework.stereotype.Service;
import com.citas.model.Doctor;
import com.citas.repository.DoctorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public Doctor guardarDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> listarDoctores() {
        return doctorRepository.findAll();
    }

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor crear(Doctor doctor) {
        if(doctor.getNombre() == null || doctor.getEspecialidad() == null) {
            throw new IllegalArgumentException("Nombre y especialidad son obligatorios");
        }
        doctor.setActivo(true);
        return doctorRepository.save(doctor);
    }

    public List<Doctor> listar() {
        return doctorRepository.findAll();
    }

    public Doctor obtenerPorId(Long id) {
        Optional<Doctor> doctor = doctorRepository.findById(id);
        if(doctor.isPresent() && doctor.get().isActivo()) {
            return doctor.get();
        } else {
            throw new RuntimeException("Doctor no encontrado o inactivo");
        }
    }

    public Doctor actualizar(Long id, Doctor doctorData) {
        Doctor doctor = obtenerPorId(id);
        doctor.setNombre(doctorData.getNombre());
        doctor.setEspecialidad(doctorData.getEspecialidad());
        doctor.setTelefono(doctorData.getTelefono());
        doctor.setCorreo(doctorData.getCorreo());
        return doctorRepository.save(doctor);
    }

    public void eliminar(Long id) {
        Doctor doctor = obtenerPorId(id);
        doctor.setActivo(false);
        doctorRepository.save(doctor);
    }
}
