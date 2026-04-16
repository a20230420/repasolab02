package com.example.repasolab02.service; // Paquete donde se encuentra el servicio

import com.example.repasolab02.repository.EmployeeRepository;  // Importa el repositorio de Employee
import org.springframework.stereotype.Service;  // Marca la clase como un servicio de Spring
import org.springframework.transaction.annotation.Transactional;  // Para manejar transacciones de forma declarativa

@Service  // Marca esta clase como un servicio Spring. Esta clase contiene la lógica de negocio de la aplicación
public class EmployeeService {

    private final EmployeeRepository employeeRepository;  // Repositorio para interactuar con la base de datos

    // Constructor que inyecta el repositorio 'EmployeeRepository' en el servicio
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional  // Indica que este método debe ejecutarse dentro de una transacción.
    // Si algo falla, todo se revierte automáticamente (rollback).
    public void borrarEmpleado(Integer id) {
        // Libera los subordinados del empleado a eliminar
        employeeRepository.liberarSubordinados(id);

        // Libera los departamentos gestionados por el empleado
        employeeRepository.liberarDepartamentosGerenciados(id);

        // Borra el historial de trabajo del empleado
        employeeRepository.borrarHistorial(id);

        // Elimina al empleado de la base de datos
        employeeRepository.deleteById(id);
    }
}
