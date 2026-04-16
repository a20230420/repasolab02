package com.example.repasolab02.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  // Marca la clase como una entidad JPA, mapeada a una tabla en la base de datos
@Table(name = "locations")  // Especifica que esta entidad se mapea a la tabla 'locations' en la base de datos
public class Location {

    @Id  // Define este campo como la clave primaria de la entidad
    @Column(name = "location_id")  // Mapea el atributo 'locationId' a la columna 'location_id' en la base de datos
    private Integer locationId;  // Identificador único para cada ubicación

    @Column(name = "city", nullable = false)  // Mapea 'city' a la columna 'city'. No puede ser nulo en la base de datos
    private String city;  // Ciudad asociada a la ubicación

    // Métodos getters y setters para acceder y modificar los atributos

    public Integer getLocationId() {
        return locationId;
    }

    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}