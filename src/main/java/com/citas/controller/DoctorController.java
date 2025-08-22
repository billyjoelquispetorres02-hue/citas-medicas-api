package com.citas.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.citas.model.Doctor;
import com.citas.service.DoctorService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctores")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }
    
    @PostMapping("/doctores")
    public Doctor crearDoctor(@RequestBody Doctor doctor) {
        return doctorService.guardarDoctor(doctor);
    }

    @PostMapping
    public ResponseEntity<Doctor> crear(@RequestBody Doctor doctor) {
        try {
            Doctor creado = doctorService.crear(doctor);
            return new ResponseEntity<>(creado, HttpStatus.CREATED);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public List<Doctor> listar() {
        return doctorService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> obtener(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(doctorService.obtenerPorId(id));
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> actualizar(@PathVariable Long id, @RequestBody Doctor doctor) {
        try {
            return ResponseEntity.ok(doctorService.actualizar(id, doctor));
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            doctorService.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
