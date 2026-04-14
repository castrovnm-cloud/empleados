package com.vanessa.empleados.controller;

import com.vanessa.empleados.dto.EmployeeRequest;
import com.vanessa.empleados.dto.EmployeeResponse;
import com.vanessa.empleados.entity.Employee;
import com.vanessa.empleados.service.EmployeeService;
import com.vanessa.empleados.util.EmployeeMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * Controlador REST para la gestión de empleados.
 * Expone endpoints para CRUD de empleados y consulta de subordinados.
 */
@RestController
@RequestMapping("/api/empleados")
public class EmployeeController {

    // Servicio que encapsula la lógica de negocio de empleados
    private final EmployeeService service;

    // Inyección de dependencias por constructor (forma recomendada)
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    /**
     * Crea un nuevo empleado.
     * Valida el request y devuelve la representación creada con ubicación (Location header).
     */
    @PostMapping
    public ResponseEntity<EmployeeResponse> create(
            @Valid @RequestBody EmployeeRequest req
    ) {
        Employee saved = service.create(req);

        return ResponseEntity
                .created(URI.create("/api/empleados/" + saved.getId()))
                .body(EmployeeMapper.toResponse(saved));
    }

    /**
     * Obtiene un empleado por su ID.
     * Lanza NotFoundException si el empleado no existe.
     */
    @GetMapping("/{id}")
    public EmployeeResponse getById(@PathVariable Long id) {
        return EmployeeMapper.toResponse(service.getById(id));
    }

    /**
     * Lista todos los empleados.
     */
    @GetMapping
    public List<EmployeeResponse> list() {
        return service.list()
                .stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }

    /**
     * Actualiza un empleado existente.
     * Valida el request antes de aplicar los cambios.
     */
    @PutMapping("/{id}")
    public EmployeeResponse update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest req
    ) {
        return EmployeeMapper.toResponse(service.update(id, req));
    }

    /**
     * Elimina un empleado por ID.
     * El borrado del manager se maneja en base de datos con ON DELETE SET NULL.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Obtiene los empleados subordinados de un manager.
     */
    @GetMapping("/{id}/subordinados")
    public List<EmployeeResponse> subordinates(@PathVariable Long id) {
        return service.listByManager(id)
                .stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }
}