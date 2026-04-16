package com.example.repasolab02.repository;

import com.example.repasolab02.entity.Employee;  // Importa la entidad 'Employee' que se usará en el repositorio

import org.springframework.data.jpa.repository.*;  // Importa las interfaces necesarias de Spring Data JPA
import org.springframework.data.repository.query.Param;  // Importa la anotación @Param para pasar parámetros a las consultas
import org.springframework.stereotype.Repository;  // Marca la interfaz como un repositorio de Spring

import java.util.List;  // Para usar List, que devuelve múltiples resultados

@Repository  // Marca esta interfaz como un repositorio, lo que le permite a Spring manejarla
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // JpaRepository proporciona métodos CRUD básicos como 'save()', 'findAll()', 'delete()', etc.
    // Definición de una consulta personalizada con la anotación @Query usando JPQL
    @Query(""" 
            select distinct e  
            from Employee e  
            left join fetch e.job j  
            left join fetch e.department d  
            left join fetch d.location l  
            left join fetch e.manager m  
            where (:texto is null or trim(:texto) = '' or  
                   lower(coalesce(e.firstName,'')) like lower(concat('%', :texto, '%')) or  
                   lower(coalesce(e.lastName,'')) like lower(concat('%', :texto, '%')) or  
                   lower(coalesce(j.jobTitle,'')) like lower(concat('%', :texto, '%')) or  
                   lower(coalesce(d.departmentName,'')) like lower(concat('%', :texto, '%')) or  
                   lower(coalesce(l.city,'')) like lower(concat('%', :texto, '%')))  
            order by e.employeeId  
            """)

    // Selecciona todos los empleados de forma única
    // De la entidad Employee
    // Realiza un join de la entidad 'Employee' con 'Job', recuperando todos los trabajos
    // Realiza un join con la entidad 'Department', recuperando todos los departamentos
    // Realiza un join con la entidad 'Location', recuperando todas las ubicaciones
    // Realiza un join con la entidad 'Employee' (como manager), recuperando todos los jefes
    // Si 'texto' es null o vacío, no filtra
    // Filtra por el primer nombre
    // Filtra por el apellido
    // Filtra por el título del trabajo
    // Filtra por el nombre del departamento
    // Filtra por la ciudad de la ubicación
    // Ordena los resultados por el ID del empleado

    List<Employee> buscarEmpleados(@Param("texto") String texto);  // Método para buscar empleados según el texto proporcionado

    // Consulta para obtener todos los empleados ordenados por nombre y apellido
    List<Employee> findAllByOrderByFirstNameAscLastNameAsc();  // Ordena los empleados por 'firstName' y 'lastName' en orden ascendente

    // Consulta para liberar los subordinados de un jefe específico
    @Modifying  // Indica que la consulta realiza una modificación en la base de datos
    @Query(value = "update employees set manager_id = null where manager_id = :id", nativeQuery = true)  // Actualiza los empleados estableciendo 'manager_id' como null para los empleados con un determinado manager
    void liberarSubordinados(@Param("id") Integer id);  // Método para liberar los subordinados de un empleado (por ID)

    // Consulta para liberar los departamentos gestionados por un jefe específico
    @Modifying  // Marca la consulta como modificadora
    @Query(value = "update departments set manager_id = null where manager_id = :id", nativeQuery = true)  // Actualiza los departamentos estableciendo 'manager_id' como null
    void liberarDepartamentosGerenciados(@Param("id") Integer id);  // Método para liberar los departamentos gestionados por un jefe (por ID)

    // Consulta para borrar el historial de trabajo de un empleado específico
    @Modifying  // Marca la consulta como modificadora
    @Query(value = "delete from job_history where employee_id = :id", nativeQuery = true)  // Elimina los registros de historial de trabajo asociados al empleado con el ID dado
    void borrarHistorial(@Param("id") Integer id);  // Método para eliminar el historial de trabajo de un empleado (por ID)
}
