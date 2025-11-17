package com.academia.asistenciaP.service;

import com.academia.asistenciaP.dto.EstudianteDTO;
import com.academia.asistenciaP.dto.EstudianteResponseDTO;
import com.academia.asistenciaP.model.Estudiante;

import java.util.List;

public interface EstudianteService {

    List<EstudianteResponseDTO> obtenerTodos();

    EstudianteResponseDTO obtenerPorId (long id);

    EstudianteResponseDTO crear (EstudianteDTO estudiante);

    EstudianteResponseDTO actualizar (Long id, EstudianteDTO dto);

    void eliminar (Long id);

}
