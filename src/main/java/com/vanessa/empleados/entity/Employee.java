package com.vanessa.empleados.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employees")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false)
    private String nombre;

    @Size(max = 200)
    private String direccion;

    @NotBlank
    @Size(max = 80)
    private String puesto;

    @Pattern(regexp = "^[+\\d\\s\\-()]{7,20}$", message = "Teléfono no válido")
    @Size(max = 30)
    private String telefono;

    // Muchos empleados pueden tener el mismo manager
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private Employee manager;

    // Un empleado puede tener muchos subordinados
    @OneToMany(mappedBy = "manager", cascade = CascadeType.ALL)
    private List<Employee> subordinados = new ArrayList<>();

    // --- Getters ---
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getPuesto() { return puesto; }
    public String getTelefono() { return telefono; }
    public Employee getManager() { return manager; }
    public List<Employee> getSubordinados() { return subordinados; }

    // --- Setters ---
    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setManager(Employee manager) { this.manager = manager; }
    public void setSubordinados(List<Employee> subordinados) { this.subordinados = subordinados; }
}
