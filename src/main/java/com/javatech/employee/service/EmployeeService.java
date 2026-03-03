package com.javatech.employee.service;

import com.javatech.employee.advise.UserNotFoundException;
import com.javatech.employee.entity.Employee;
import com.javatech.employee.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    public Employee saveEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee getEmployeeById(Integer id) throws UserNotFoundException {
        return employeeRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User Not found in records"));
    }

    public List<Employee> getEmployeeByCity(String city) throws UserNotFoundException {
        List<Employee> list = employeeRepository.findByAddressCity(city);
        if(list.isEmpty()){
            throw new UserNotFoundException("User Not found in records");
        }else{
            return list;
        }
    }

    public List<Employee> getAllEmployee(){
        return employeeRepository.findAll();
    }

    public List<Employee> findEmployeeBySalary(Double min, Double max) throws UserNotFoundException {
        if (min == null || max == null) {
            throw new IllegalArgumentException("Salary range cannot be null");
        }

        if (min > max) {
            throw new IllegalArgumentException("Min salary cannot be greater than max salary");
        }

        List<Employee> list = employeeRepository
                .findEmployeeBySalaryRange(min, max);

        if (list.isEmpty()) {
            throw new UserNotFoundException("No employees found in this salary range");
        }

        return list;
    }
}
