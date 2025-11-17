package com.academia.asistenciaP.service;

import com.academia.asistenciaP.dto.EstudianteDTO;
import com.academia.asistenciaP.dto.EstudianteResponseDTO;
import com.academia.asistenciaP.exception.NotFoundException;
import com.academia.asistenciaP.model.Estudiante;
import com.academia.asistenciaP.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository repository;
    //Inyeccion de dependencia
    public EstudianteServiceImpl(EstudianteRepository repository){
        this.repository =repository;
    }

    private EstudianteResponseDTO mapToDTO(Estudiante e){
        EstudianteResponseDTO dto = new EstudianteResponseDTO();
        dto.setId(e.getId());
        dto.setNombre(e.getNombre());
        dto.setCorreo(e.getCorreo());
        return dto;
    }
    private void mapToEntity(EstudianteDTO dto, Estudiante entity){
        entity.setNombre(dto.getNombre());
        entity.setCorreo(dto.getCorreo());
    }
    @Override
    public List<EstudianteResponseDTO> obtenerTodos(){
        return  repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EstudianteResponseDTO obtenerPorId(long id) {
        Estudiante e = repository.findById(id)
                .orElseThrow(()->new NotFoundException("no encontrado"));
        return mapToDTO(e);

    }

    @Override
    public EstudianteResponseDTO crear(EstudianteDTO dto) {
        Estudiante nuevo = new Estudiante();
        mapToEntity(dto, nuevo);
        return mapToDTO(repository.save(nuevo));
    }

    @Override
    public EstudianteResponseDTO actualizar(Long id, EstudianteDTO dto) {
        Estudiante existente  = repository.findById(id)
                .orElseThrow(()->new NotFoundException("no se encuentra"));
        mapToEntity(dto,existente);

        return mapToDTO(repository.save(existente));
    }

    @Override
    public void eliminar(Long id) {
        Estudiante existente = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encuentra el estudiante"));
        repository.delete(existente);
    }



}
