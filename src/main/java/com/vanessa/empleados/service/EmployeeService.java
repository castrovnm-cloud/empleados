package com.vanessa.empleados.service;

import com.vanessa.empleados.dto.EmployeeRequest;
import com.vanessa.empleados.entity.Employee;
import com.vanessa.empleados.exception.NotFoundException;
import com.vanessa.empleados.repository.EmployeeRepository;
import com.vanessa.empleados.util.EmployeeMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Employee create(EmployeeRequest req) {
        Employee e = new Employee();
        EmployeeMapper.updateEntityFromRequest(req, e);
        if (req.getManagerId() != null) {
            Employee manager = repo.findById(req.getManagerId())
                    .orElseThrow(() -> new NotFoundException("Manager no encontrado: " + req.getManagerId()));
            e.setManager(manager);
        }
        return repo.save(e);
    }

    @Transactional(readOnly = true)
    public Employee getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Empleado no encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public List<Employee> list() {
        return repo.findAll();
    }

    @Transactional
    public Employee update(Long id, EmployeeRequest req) {
        Employee e = getById(id);
        EmployeeMapper.updateEntityFromRequest(req, e);

        if (req.getManagerId() != null) {
            if (req.getManagerId().equals(id)) {
                throw new IllegalArgumentException("Un empleado no puede ser su propio manager");
            }
            Employee manager = repo.findById(req.getManagerId())
                    .orElseThrow(() -> new NotFoundException("Manager no encontrado: " + req.getManagerId()));
            e.setManager(manager);
        } else {
            e.setManager(null);
        }
        return repo.save(e);
    }

    @Transactional
    public void delete(Long id) {
        Employee e = getById(id);
        // Liberar subordinados para no dejar FK al borrar
        for (Employee sub : e.getSubordinados()) {
            sub.setManager(null);
        }
        repo.delete(e);
    }

    @Transactional(readOnly = true)
    public List<Employee> listByManager(Long managerId) {
        return repo.findByManager_Id(managerId);
    }
}