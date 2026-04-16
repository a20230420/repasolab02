package com.example.repasolab02.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  // Marca la clase como una entidad JPA, mapeada a una tabla en la base de datos
@Table(name = "jobs")  // Especifica que esta entidad se mapea a la tabla 'jobs' en la base de datos
public class Job {

    @Id  // Define este campo como la clave primaria de la entidad
    @Column(name = "job_id")  // Mapea el atributo 'jobId' a la columna 'job_id' en la base de datos
    private String jobId;  // Identificador único para cada puesto de trabajo

    @Column(name = "job_title", nullable = false)  // Mapea 'jobTitle' a la columna 'job_title'. No puede ser nulo en la base de datos
    private String jobTitle;  // El título del puesto de trabajo

    // Métodos getters y setters para acceder y modificar los atributos

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }
}
