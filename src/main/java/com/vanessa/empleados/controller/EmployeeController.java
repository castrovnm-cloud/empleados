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

@RestController
@RequestMapping("/api/empleados")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeRequest req) {
        Employee saved = service.create(req);
        return ResponseEntity.created(URI.create("/api/empleados/" + saved.getId()))
                .body(EmployeeMapper.toResponse(saved));
    }

    @GetMapping("/{id}")
    public EmployeeResponse getById(@PathVariable Long id) {
        return EmployeeMapper.toResponse(service.getById(id));
    }

    @GetMapping
    public List<EmployeeResponse> list() {
        return service.list().stream().map(EmployeeMapper::toResponse).toList();
    }

    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable Long id, @Valid @RequestBody EmployeeRequest req) {
        return EmployeeMapper.toResponse(service.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/subordinados")
    public List<EmployeeResponse> subordinates(@PathVariable Long id) {
        return service.listByManager(id).stream().map(EmployeeMapper::toResponse).toList();
    }
}