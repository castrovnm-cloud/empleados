package com.vanessa.empleados.util;

import com.vanessa.empleados.dto.EmployeeRequest;
import com.vanessa.empleados.dto.EmployeeResponse;
import com.vanessa.empleados.entity.Employee;

import java.util.stream.Collectors;
import java.util.List;

public class EmployeeMapper {

    public static void updateEntityFromRequest(EmployeeRequest req, Employee entity) {
        entity.setNombre(req.getNombre());
        entity.setDireccion(req.getDireccion());
        entity.setPuesto(req.getPuesto());
        entity.setTelefono(req.getTelefono());
        // manager se resuelve en el servicio
    }

    public static EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(
                e.getId(),
                e.getNombre(),
                e.getDireccion(),
                e.getPuesto(),
                e.getTelefono(),
                e.getManager() != null ? e.getManager().getId() : null,
                e.getSubordinados() != null
                        ? e.getSubordinados().stream().map(Employee::getId).collect(Collectors.toList())
                        : List.of()
        );
    }
}
