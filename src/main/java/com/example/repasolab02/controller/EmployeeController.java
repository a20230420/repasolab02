package com.example.repasolab02.controller;  // Paquete donde se encuentra el controlador

import com.example.repasolab02.dto.EmployeeForm;  // Importa el DTO para los empleados
import com.example.repasolab02.entity.Department;  // Importa la entidad Department
import com.example.repasolab02.entity.Employee;  // Importa la entidad Employee
import com.example.repasolab02.entity.Job;  // Importa la entidad Job
import com.example.repasolab02.repository.DepartmentRepository;  // Importa el repositorio de Department
import com.example.repasolab02.repository.EmployeeRepository;  // Importa el repositorio de Employee
import com.example.repasolab02.repository.JobRepository;  // Importa el repositorio de Job
import com.example.repasolab02.service.EmployeeService;  // Importa el servicio de Employee
import org.springframework.stereotype.Controller;  // Marca la clase como un controlador de Spring
import org.springframework.ui.Model;  // Importa la clase Model para pasar datos a la vista
import org.springframework.web.bind.annotation.*;  // Importa las anotaciones para mapear las rutas HTTP
import org.springframework.web.servlet.mvc.support.RedirectAttributes;  // Para agregar atributos a las redirecciones

import java.time.LocalDateTime;  // Importa LocalDateTime para manejar fechas y horas
import java.util.List;  // Para usar List, que contiene varios elementos
import java.util.Optional;  // Para manejar valores opcionales
import java.util.stream.Collectors;  // Para trabajar con Streams y filtrar datos

@Controller  // Marca esta clase como un controlador de Spring
@RequestMapping("/employee")  // La ruta base para las peticiones relacionadas con los empleados
public class EmployeeController {

    private final EmployeeRepository employeeRepository;  // Repositorio de empleados
    private final JobRepository jobRepository;  // Repositorio de trabajos
    private final DepartmentRepository departmentRepository;  // Repositorio de departamentos
    private final EmployeeService employeeService;  // Servicio para manejar lógica de negocio

    // Constructor que inyecta los repositorios y el servicio en el controlador
    public EmployeeController(EmployeeRepository employeeRepository,
                              JobRepository jobRepository,
                              DepartmentRepository departmentRepository,
                              EmployeeService employeeService) {
        this.employeeRepository = employeeRepository;
        this.jobRepository = jobRepository;
        this.departmentRepository = departmentRepository;
        this.employeeService = employeeService;
    }

    // Método para listar empleados con un filtro de búsqueda opcional
    @GetMapping({"", "/"})
    public String lista(@RequestParam(value = "texto", required = false) String texto, Model model) {
        // Busca empleados según el texto de búsqueda, si está presente
        model.addAttribute("employees", employeeRepository.buscarEmpleados(texto));
        model.addAttribute("texto", texto == null ? "" : texto);  // Agrega el texto de búsqueda al modelo
        return "list";  // Devuelve la vista 'list'
    }

    // Método para mostrar el formulario para crear un nuevo empleado
    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("employeeForm", new EmployeeForm());  // Crea un nuevo formulario para el empleado
        cargarCombos(model, null);  // Carga los combos de opciones (puestos, departamentos, jefes)
        return "form";  // Devuelve la vista 'form'
    }

    // Método para mostrar el formulario de edición de un empleado existente
    @GetMapping("/edit")
    public String editar(@RequestParam("id") Integer id,
                         Model model,
                         RedirectAttributes attr) {

        // Busca el empleado por ID
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);

        // Si el empleado no existe, redirige con un mensaje de error
        if (optionalEmployee.isEmpty()) {
            attr.addFlashAttribute("msgError", "El empleado no existe");
            return "redirect:/employee";  // Redirige a la lista de empleados
        }

        // Convierte el empleado a un formulario y lo agrega al modelo
        model.addAttribute("employeeForm", convertirAForm(optionalEmployee.get()));
        cargarCombos(model, id);  // Carga los combos para la edición (puestos, departamentos, jefes)
        return "form";  // Devuelve la vista 'form' con los datos del empleado para editar
    }

    // Método para guardar un nuevo empleado o actualizar uno existente
    @PostMapping("/save")
    public String guardar(@ModelAttribute("employeeForm") EmployeeForm form,
                          RedirectAttributes attr) {

        // Busca el puesto y el departamento
        Optional<Job> optionalJob = jobRepository.findById(form.getJobId());
        Optional<Department> optionalDepartment = departmentRepository.findById(form.getDepartmentId());

        // Si el puesto o el departamento no existen, redirige con un mensaje de error
        if (optionalJob.isEmpty() || optionalDepartment.isEmpty()) {
            attr.addFlashAttribute("msgError", "Puesto o departamento inválido");
            return "redirect:/employee";  // Redirige a la lista de empleados
        }

        Employee employee;

        // Si el empleado es nuevo, crea una nueva instancia
        if (form.getEmployeeId() == null) {
            employee = new Employee();
            employee.setHireDate(LocalDateTime.now());  // Establece la fecha de contratación
        } else {
            // Si el empleado existe, lo actualiza
            Optional<Employee> optionalEmployee = employeeRepository.findById(form.getEmployeeId());
            if (optionalEmployee.isEmpty()) {
                attr.addFlashAttribute("msgError", "El empleado no existe");
                return "redirect:/employee";  // Redirige a la lista de empleados
            }
            employee = optionalEmployee.get();
        }

        // Establece los atributos del empleado desde el formulario
        employee.setFirstName(form.getFirstName());
        employee.setLastName(form.getLastName());
        employee.setEmail(form.getEmail());
        employee.setSalary(form.getSalary());
        employee.setJob(optionalJob.get());
        employee.setDepartment(optionalDepartment.get());

        // Si se proporciona un manager, lo asigna al empleado
        if (form.getManagerId() != null) {
            Optional<Employee> optionalManager = employeeRepository.findById(form.getManagerId());
            employee.setManager(optionalManager.orElse(null));
        } else {
            employee.setManager(null);
        }

        // Guarda el empleado en la base de datos
        employeeRepository.save(employee);

        // Redirige con un mensaje de éxito
        if (form.getEmployeeId() == null) {
            attr.addFlashAttribute("msgOk", "Empleado creado exitosamente");
        } else {
            attr.addFlashAttribute("msgOk", "Empleado actualizado exitosamente");
        }

        return "redirect:/employee";  // Redirige a la lista de empleados
    }

    // Método para borrar un empleado
    @GetMapping("/delete")
    public String borrar(@RequestParam("id") Integer id, RedirectAttributes attr) {
        // Si el empleado no existe, redirige con un mensaje de error
        if (!employeeRepository.existsById(id)) {
            attr.addFlashAttribute("msgError", "El empleado no existe");
            return "redirect:/employee";  // Redirige a la lista de empleados
        }

        // Llama al servicio para borrar al empleado
        employeeService.borrarEmpleado(id);
        attr.addFlashAttribute("msgOk", "Empleado borrado exitosamente");
        return "redirect:/employee";  // Redirige a la lista de empleados
    }

    // Método privado para cargar los combos de opciones (puestos, departamentos, jefes)
    private void cargarCombos(Model model, Integer employeeIdActual) {
        model.addAttribute("jobs", jobRepository.findAllByOrderByJobTitleAsc());
        model.addAttribute("departments", departmentRepository.findAllByOrderByDepartmentNameAsc());

        // Filtra los jefes para que no se incluya el empleado actual (en caso de edición)
        List<Employee> managers = employeeRepository.findAllByOrderByFirstNameAscLastNameAsc();
        if (employeeIdActual != null) {
            managers = managers.stream()
                    .filter(e -> !e.getEmployeeId().equals(employeeIdActual))
                    .collect(Collectors.toList());
        }
        model.addAttribute("managers", managers);  // Agrega la lista de jefes al modelo
    }

    // Método privado para convertir un empleado a un formulario
    private EmployeeForm convertirAForm(Employee employee) {
        EmployeeForm form = new EmployeeForm();
        form.setEmployeeId(employee.getEmployeeId());
        form.setFirstName(employee.getFirstName());
        form.setLastName(employee.getLastName());
        form.setEmail(employee.getEmail());
        form.setSalary(employee.getSalary());

        if (employee.getJob() != null) {
            form.setJobId(employee.getJob().getJobId());
        }

        if (employee.getManager() != null) {
            form.setManagerId(employee.getManager().getEmployeeId());
        }

        if (employee.getDepartment() != null) {
            form.setDepartmentId(employee.getDepartment().getDepartmentId());
        }

        return form;  // Devuelve el formulario con los datos del empleado
    }
}