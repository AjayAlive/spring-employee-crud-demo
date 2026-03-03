package com.javatech.employee;

import com.javatech.employee.entity.Employee;
import com.javatech.employee.repository.EmployeeRepository;
import com.javatech.employee.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
class EmployeeCrudApplicationTests {

    @Autowired
	private EmployeeService employeeService;

    @MockitoBean
    private EmployeeRepository  employeeRepository;

    @Test
    public void getAllEmployeeTest(){
        when(employeeRepository.findAll()).thenReturn(
                Arrays.asList(new Employee(121,"Dummy",50, 2000.0,null)
                        ,new Employee(122,"Dummy",50, 1000.0,null),
                        new Employee(123,"Dummy",50, 5000.0,null)));
        assertEquals(3,employeeService.getAllEmployee().size());
    }
}
