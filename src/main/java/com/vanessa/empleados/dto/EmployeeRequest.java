package com.vanessa.empleados.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para la creación y actualización de empleados.
 * Contiene validaciones para garantizar integridad de datos
 * antes de llegar a la capa de servicio.
 */
public class EmployeeRequest {

    /**
     * Nombre del empleado.
     * Obligatorio y limitado a 100 caracteres.
     */
    @NotBlank
    @Size(max = 100)
    private String nombre;

    /**
     * Dirección del empleado.
     * Campo opcional.
     */
    @Size(max = 200)
    private String direccion;

    /**
     * Puesto del empleado.
     * Obligatorio y limitado a 80 caracteres.
     */
    @NotBlank
    @Size(max = 80)
    private String puesto;

    /**
     * Teléfono del empleado.
     * Valida formato básico de número telefónico.
     * Campo opcional.
     */
    @Pattern(
        regexp = "^[+\\d\\s\\-()]{7,20}$",
        message = "Teléfono no válido"
    )
    @Size(max = 30)
    private String telefono;

    /**
     * ID del manager del empleado.
     * Puede ser null si el empleado no tiene manager.
     */
    private Long managerId;

    // ===== Getters =====

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getPuesto() {
        return puesto;
    }

    public String getTelefono() {
        return telefono;
    }

    public Long getManagerId() {
        return managerId;
    }

    // ===== Setters =====

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }
}