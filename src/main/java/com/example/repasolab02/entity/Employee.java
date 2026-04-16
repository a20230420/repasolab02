package com.example.repasolab02.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity  // Marca la clase como una entidad JPA, mapeada a una tabla en la base de datos
@Table(name = "employees")  // Especifica el nombre de la tabla a la que se mapea la entidad (en este caso, 'employees')
public class Employee {

    @Id  // Define este campo como la clave primaria de la entidad
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // La clave primaria se generará automáticamente (por ejemplo, con AUTO_INCREMENT en MySQL)
    @Column(name = "employee_id")  // Mapea este atributo a la columna 'employee_id' en la base de datos
    private Integer employeeId;  // Identificador único del empleado

    @Column(name = "first_name")  // Mapea el atributo 'firstName' a la columna 'first_name'
    private String firstName;  // Nombre del empleado

    @Column(name = "last_name", nullable = false)  // 'last_name' no puede ser nulo en la base de datos
    private String lastName;  // Apellido del empleado

    @Column(name = "email", nullable = false, unique = true)  // La columna 'email' no puede ser nula y debe ser única
    private String email;  // Correo electrónico del empleado

    @Column(name = "phone_number")  // Mapea 'phone_number' a la columna 'phone_number'
    private String phoneNumber;  // Número de teléfono del empleado

    @Column(name = "hire_date", nullable = false)  // La columna 'hire_date' no puede ser nula
    private LocalDateTime hireDate;  // Fecha de contratación del empleado

    @ManyToOne(fetch = FetchType.LAZY)  // Relación de muchos a uno con la entidad 'Job'. Carga perezosa (Lazy loading)
    @JoinColumn(name = "job_id")  // La clave foránea 'job_id' en la tabla 'employees' hace referencia a la tabla 'job'
    private Job job;  // El trabajo o puesto que ocupa el empleado

    @Column(name = "salary")  // Mapea la columna 'salary' de la base de datos
    private BigDecimal salary;  // Salario del empleado

    @ManyToOne(fetch = FetchType.LAZY)  // Relación de muchos a uno con la entidad 'Employee' (el jefe del empleado)
    @JoinColumn(name = "manager_id")  // La clave foránea 'manager_id' hace referencia al jefe (manager) en la misma tabla 'employees'
    private Employee manager;  // El jefe o supervisor del empleado

    @ManyToOne(fetch = FetchType.LAZY)  // Relación de muchos a uno con la entidad 'Department'
    @JoinColumn(name = "department_id")  // La clave foránea 'department_id' en la tabla 'employees' hace referencia a la tabla 'departments'
    private Department department;  // Departamento al que pertenece el empleado

    @Transient  // Indica que este atributo no se debe mapear a la base de datos (es solo para uso temporal, como en formularios)
    private String password;  // Contraseña (solo para uso visual en el formulario)

    // Métodos getters y setters para acceder a los atributos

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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDateTime getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDateTime hireDate) {
        this.hireDate = hireDate;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}