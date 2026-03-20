package com.vanessa.empleados.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EmployeeRequest {
    @NotBlank @Size(max = 100)
    private String nombre;
    @Size(max = 200)
    private String direccion;
    @NotBlank @Size(max = 80)
    private String puesto;
    @Pattern(regexp = "^[+\\d\\s\\-()]{7,20}$", message = "Teléfono no válido")
    @Size(max = 30)
    private String telefono;

    private Long managerId;

    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getPuesto() { return puesto; }
    public String getTelefono() { return telefono; }
    public Long getManagerId() { return managerId; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setManagerId(Long managerId) { this.managerId = managerId; }
}