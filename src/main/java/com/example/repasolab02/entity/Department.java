package com.example.repasolab02.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "departments")  // Mapea la clase 'Department' a la tabla 'departments' en la base de datos
public class Department {

    @Id  // Define que este campo es la clave primaria de la entidad
    @Column(name = "department_id")  // Mapea este atributo a la columna 'department_id' en la tabla
    private Integer departmentId;  // El identificador único para cada departamento

    @Column(name = "department_name", nullable = false)  // Mapea 'department_name' a la columna correspondiente en la tabla. No puede ser nulo
    private String departmentName;  // El nombre del departamento

    @ManyToOne(fetch = FetchType.LAZY)  // Define una relación de muchos a uno con la entidad 'Location'. La carga es perezosa (Lazy loading).
    @JoinColumn(name = "location_id")  // Mapea la columna 'location_id' como la clave foránea en la tabla 'departments'
    private Location location;  // Relación con la entidad 'Location'. Cada departamento pertenece a una ubicación

    // Métodos getters y setters para acceder y modificar los atributos

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}