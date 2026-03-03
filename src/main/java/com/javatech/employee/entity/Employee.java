package com.javatech.employee.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "employee_tbl")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Name is required")
    private String name;

    @Max(value = 70, message = "Age should not more than 70")
    @Min(value = 18, message = "Age should not less than 18")
    private int age;
    private double salary;

    @OneToOne(cascade = CascadeType.ALL)
    private Address address;
}
