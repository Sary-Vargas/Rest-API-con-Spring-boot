package com.crud.crud3.controller;

import com.crud.crud3.model.Docente;
import com.crud.crud3.service.DocenteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/docentes")
public class DocenteController {

    private final DocenteService docenteService;

    // Inyección de dependencias vía constructor
    public DocenteController(DocenteService docenteService) {
        this.docenteService = docenteService;
    }

    // Obtener todos los docentes
    @GetMapping
    public List<Docente> getAllDocentes() {
        return docenteService.getAllDocentes();
    }

    // Obtener un docente por ID
    @GetMapping("/{id}")
    public Docente getDocenteById(@PathVariable Long id) {
        return docenteService.getDocenteById(id);
    }

    // Crear un nuevo docente
    @PostMapping
    public Docente createDocente(@Valid @RequestBody Docente newDocente) {
        return docenteService.createDocente(newDocente);
    }

    // Actualizar un docente existente
    @PutMapping("/{id}")
    public Docente updateDocente(@PathVariable Long id, @Valid @RequestBody Docente docenteDetails) {
        return docenteService.updateDocente(id, docenteDetails);
    }

    // Eliminar un docente
    @DeleteMapping("/{id}")
    public void deleteDocente(@PathVariable Long id) {
        docenteService.deleteDocente(id);
    }
}
