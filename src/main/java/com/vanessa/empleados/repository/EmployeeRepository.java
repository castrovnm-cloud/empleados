package com.vanessa.empleados.repository;

import com.vanessa.empleados.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByManager_Id(Long managerId);
}
