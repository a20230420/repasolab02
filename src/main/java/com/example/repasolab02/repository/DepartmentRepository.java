package com.example.repasolab02.repository;


import com.example.repasolab02.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;  // Importa JpaRepository para usar métodos básicos de acceso a datos
import org.springframework.stereotype.Repository;  // Marca la interfaz como un repositorio de Spring

import java.util.List;  // Para usar List, que devuelve múltiples resultados

@Repository  // Marca esta interfaz como un repositorio, lo que le permite a Spring manejarla
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    // JpaRepository proporciona métodos CRUD básicos como 'save()', 'findAll()', 'delete()', etc.

    // Método de consulta personalizada que ordena los departamentos por su nombre en orden ascendente
    List<Department> findAllByOrderByDepartmentNameAsc();  // Encuentra todos los departamentos y ordénalos por nombre en orden ascendente
}