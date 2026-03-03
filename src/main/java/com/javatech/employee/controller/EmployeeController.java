package com.javatech.employee.controller;

import com.javatech.employee.advise.UserNotFoundException;
import com.javatech.employee.entity.Employee;
import com.javatech.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public Employee addEmployee(@Valid @RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) throws UserNotFoundException {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/employee/city")
    public List<Employee> getEmployeeByCity(@RequestParam String city) throws UserNotFoundException {
        return employeeService.getEmployeeByCity(city);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployee();
    }

    @GetMapping("/employee/salary")
    public List<Employee> getEmployeeBySalary(@RequestParam Double minSalary, @RequestParam Double maxSalary) throws UserNotFoundException {
        return employeeService.findEmployeeBySalary(minSalary, maxSalary);
    }
}
