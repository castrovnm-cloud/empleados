package com.vanessa.empleados.dto;

import java.util.List;

public class EmployeeResponse {
    private Long id;
    private String nombre;
    private String direccion;
    private String puesto;
    private String telefono;
    private Long managerId;
    private List<Long> subordinadoIds;

    public EmployeeResponse(Long id, String nombre, String direccion, String puesto, String telefono,
                            Long managerId, List<Long> subordinadoIds) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.puesto = puesto;
        this.telefono = telefono;
        this.managerId = managerId;
        this.subordinadoIds = subordinadoIds;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getPuesto() { return puesto; }
    public String getTelefono() { return telefono; }
    public Long getManagerId() { return managerId; }
    public List<Long> getSubordinadoIds() { return subordinadoIds; }
}
