package com.citas.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.citas.repository.DoctorRepository;
import com.citas.model.Doctor;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;



public class DoctorServiceTest {

    @InjectMocks
    private DoctorService doctorService;

    @Mock
    private DoctorRepository doctorRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGuardarDoctor() {
        Doctor doctor = new Doctor();
        doctor.setNombre("Dr. Perez");
        doctor.setEspecialidad("Cardiología");

        when(doctorRepository.save(doctor)).thenReturn(doctor);

        Doctor resultado = doctorService.guardarDoctor(doctor);
        assertEquals("Dr. Perez", resultado.getNombre());
        assertEquals("Cardiología", resultado.getEspecialidad());
    }

    @Test
    void testListarDoctores() {
        Doctor doc1 = new Doctor(); doc1.setNombre("Dr. Perez");
        Doctor doc2 = new Doctor(); doc2.setNombre("Dr. Gomez");

        when(doctorRepository.findAll()).thenReturn(Arrays.asList(doc1, doc2));

        List<Doctor> lista = doctorService.listarDoctores();
        assertEquals(2, lista.size());
        assertEquals("Dr. Perez", lista.get(0).getNombre());
        assertEquals("Dr. Gomez", lista.get(1).getNombre());
    }
}
