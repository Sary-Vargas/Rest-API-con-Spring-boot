package com.crud.crud3.service;

import com.crud.crud3.exception.DocenteNotFoundException;
import com.crud.crud3.model.Docente;
import com.crud.crud3.repository.DocenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocenteService {
    private final DocenteRepository repository;

    public DocenteService(DocenteRepository repository) {
        this.repository = repository;
    }

    // Obtener todos los docentes
    public List<Docente> getAllDocentes() {
        return repository.findAll();
    }

    // Buscar un docente por ID
    public Docente getDocenteById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new DocenteNotFoundException(id));
    }

    // Crear un nuevo docente
    public Docente createDocente(Docente newDocente) {
        return repository.save(newDocente);
    }

    // Actualizar un docente
    public Docente updateDocente(Long id, Docente docenteDetails) {
        return repository.findById(id)
                .map(docente -> {
                    docente.setNombre(docenteDetails.getNombre());
                    docente.setPaterno(docenteDetails.getPaterno());
                    docente.setMaterno(docenteDetails.getMaterno());
                    docente.setSalario(docenteDetails.getSalario());
                    return repository.save(docente);
                })
                .orElseThrow(() -> new DocenteNotFoundException(id));
    }

    // Eliminar un docente
    public void deleteDocente(Long id) {
        if (!repository.existsById(id)) {
            throw new DocenteNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
