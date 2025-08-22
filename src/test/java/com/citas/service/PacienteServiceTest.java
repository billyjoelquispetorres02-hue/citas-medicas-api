package com.citas.service;

import com.citas.model.Paciente;
import com.citas.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class PacienteServiceTest {

    @InjectMocks
    private PacienteService pacienteService;

    @Mock
    private PacienteRepository pacienteRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGuardarPaciente() {
        Paciente paciente = new Paciente();
        paciente.setNombre("Juan Perez");

        when(pacienteRepository.save(paciente)).thenReturn(paciente);

        Paciente resultado = pacienteService.guardarPaciente(paciente);
        assertEquals("Juan Perez", resultado.getNombre());
    }

    @Test
    void testListarPacientes() {
        Paciente p1 = new Paciente(); p1.setNombre("Juan Perez");
        Paciente p2 = new Paciente(); p2.setNombre("Maria Gomez");

        when(pacienteRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

        List<Paciente> lista = pacienteService.listarPacientes();
        assertEquals(2, lista.size());
        assertEquals("Juan Perez", lista.get(0).getNombre());
        assertEquals("Maria Gomez", lista.get(1).getNombre());
    }
}
