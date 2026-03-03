package com.javatech.employee.repository;

import com.javatech.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByAddressCity(String city);

    @Query("SELECT e from Employee e WHERE e.salary >= :minSalary AND e.salary <= :maxSalary")
    List<Employee> findEmployeeBySalaryRange(@Param("minSalary") Double minSalary, @Param("maxSalary") Double maxSalary);

}
