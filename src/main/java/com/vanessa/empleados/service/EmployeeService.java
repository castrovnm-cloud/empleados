package com.vanessa.empleados.service;

import com.vanessa.empleados.dto.EmployeeRequest;
import com.vanessa.empleados.entity.Employee;
import com.vanessa.empleados.exception.NotFoundException;
import com.vanessa.empleados.repository.EmployeeRepository;
import com.vanessa.empleados.util.EmployeeMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio que contiene la lógica de negocio para la gestión de empleados.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    /**
     * Crea un nuevo empleado y asigna manager si se proporciona.
     */
    @Transactional
    public Employee create(EmployeeRequest req) {
        Employee e = new Employee();
        EmployeeMapper.updateEntityFromRequest(req, e);

        if (req.getManagerId() != null) {
            Employee manager = repo.findById(req.getManagerId())
                    .orElseThrow(() ->
                            new NotFoundException("Manager no encontrado: " + req.getManagerId()));
            e.setManager(manager);
        }

        return repo.save(e);
    }

    /**
     * Obtiene un empleado por ID.
     * Lanza NotFoundException si no existe.
     */
    @Transactional(readOnly = true)
    public Employee getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Empleado no encontrado: " + id));
    }

    /**
     * Lista todos los empleados.
     */
    @Transactional(readOnly = true)
    public List<Employee> list() {
        return repo.findAll();
    }

    /**
     * Actualiza un empleado existente y valida la relación manager-subordinado.
     */
    @Transactional
    public Employee update(Long id, EmployeeRequest req) {
        Employee e = getById(id);
        EmployeeMapper.updateEntityFromRequest(req, e);

        if (req.getManagerId() != null) {
            // Evita que un empleado sea su propio manager
            if (req.getManagerId().equals(id)) {
                throw new IllegalArgumentException("Un empleado no puede ser su propio manager");
            }

            Employee manager = repo.findById(req.getManagerId())
                    .orElseThrow(() ->
                            new NotFoundException("Manager no encontrado: " + req.getManagerId()));
            e.setManager(manager);
        } else {
            e.setManager(null);
        }

        return repo.save(e);
    }

    /**
     * Elimina un empleado.
     * La relación con subordinados se maneja con ON DELETE SET NULL a nivel de base de datos.
     */
    @Transactional
    public void delete(Long id) {
        Employee e = getById(id);
        repo.delete(e);
    }

    /**
     * Obtiene los empleados subordinados de un manager.
     */
    @Transactional(readOnly = true)
    public List<Employee> listByManager(Long managerId) {
        return repo.findByManager_Id(managerId);
    }
}