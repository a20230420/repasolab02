package com.example.repasolab02.dto;

import java.math.BigDecimal;

public class EmployeeForm {

    private Integer employeeId;  // Identificador único del empleado
    private String firstName;  // Nombre del empleado
    private String lastName;  // Apellido del empleado
    private String email;  // Correo electrónico del empleado
    private String password;  // Contraseña del empleado (solo visual, no se almacena en la base de datos)
    private BigDecimal salary;  // Salario del empleado
    private String jobId;  // Identificador del puesto de trabajo
    private Integer managerId;  // Identificador del jefe del empleado
    private Integer departmentId;  // Identificador del departamento al que pertenece el empleado

    // Métodos getters y setters para acceder y modificar los atributos

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public Integer getManagerId() {
        return managerId;
    }

    public void setManagerId(Integer managerId) {
        this.managerId = managerId;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}