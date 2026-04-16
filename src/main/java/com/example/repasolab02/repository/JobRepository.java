package com.example.repasolab02.repository;

import com.example.repasolab02.entity.Job;  // Importa la entidad 'Job' que se usará en el repositorio
import org.springframework.data.jpa.repository.JpaRepository;  // Importa JpaRepository para usar métodos básicos de acceso a datos
import org.springframework.stereotype.Repository;  // Marca la interfaz como un repositorio de Spring

import java.util.List;  // Para usar List, que devuelve múltiples resultados

@Repository  // Marca esta interfaz como un repositorio, lo que le permite a Spring manejarla
public interface JobRepository extends JpaRepository<Job, String> {
    // JpaRepository proporciona métodos CRUD básicos como 'save()', 'findAll()', 'delete()', etc.

    // Método de consulta personalizada para obtener todos los trabajos ordenados por título
    List<Job> findAllByOrderByJobTitleAsc();  // Ordena los trabajos por el título en orden ascendente
}