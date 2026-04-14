package com.vanessa.empleados.repository;

import com.vanessa.empleados.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Employee.
 * Proporciona operaciones CRUD y consultas derivadas.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Obtiene los empleados subordinados de un manager por su ID
    List<Employee> findByManager_Id(Long managerId);
}
