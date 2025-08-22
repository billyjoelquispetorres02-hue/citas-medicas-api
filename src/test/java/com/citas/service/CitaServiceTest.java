package com.citas.service;

import com.citas.model.Cita;
import com.citas.model.Paciente;
import com.citas.model.Doctor;
import com.citas.repository.CitaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class CitaServiceTest {

    @InjectMocks
    private CitaService citaService;

    @Mock
    private CitaRepository citaRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGuardarCita() {
        Paciente paciente = new Paciente(); paciente.setNombre("Juan Perez");
        Doctor doctor = new Doctor(); doctor.setNombre("Dr. Gomez");
        Cita cita = new Cita(paciente, doctor, LocalDate.now(), LocalTime.of(10, 0), "Pendiente", "Sin notas", true);

        when(citaRepository.save(cita)).thenReturn(cita);

        Cita resultado = citaService.guardarCita(cita);
        assertEquals("Juan Perez", resultado.getPaciente().getNombre());
        assertEquals("Dr. Gomez", resultado.getDoctor().getNombre());
        assertEquals("Pendiente", resultado.getEstado());
    }

    @Test
    void testListarCitas() {
        Cita c1 = new Cita();
        Cita c2 = new Cita();
        when(citaRepository.findAll()).thenReturn(Arrays.asList(c1, c2));

        List<Cita> lista = citaService.listarCitas();
        assertEquals(2, lista.size());
    }
}
