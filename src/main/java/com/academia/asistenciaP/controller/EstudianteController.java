package com.academia.asistenciaP.controller;

import com.academia.asistenciaP.dto.EstudianteDTO;
import com.academia.asistenciaP.dto.EstudianteResponseDTO;
import com.academia.asistenciaP.model.Estudiante;
import com.academia.asistenciaP.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService servicio;

    public  EstudianteController(EstudianteService servicio){
        this.servicio= servicio;
    }

    @PostMapping
    public EstudianteResponseDTO crear (@Valid @RequestBody EstudianteDTO dto){
        return servicio.crear(dto);
    }

    @GetMapping
    public List<EstudianteResponseDTO> listar() {
        return servicio.obtenerTodos();
    }


    @GetMapping("/{id}")
    public EstudianteResponseDTO obtenerPorId(@PathVariable Long id){
        return servicio.obtenerPorId(id);
    }
    @PutMapping("/{id}")
    public EstudianteResponseDTO actualizarEstudiante(
            @PathVariable Long id,
            @Valid @RequestBody EstudianteDTO dto){
        return servicio.actualizar(id,dto);

    }


    @DeleteMapping("/{id}")
    public void eliminarEstudiante(@PathVariable Long id){
        servicio.eliminar(id);
    }

}
