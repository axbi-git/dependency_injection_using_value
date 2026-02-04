package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class employee {

    int emp_id;
    String name;
    int age;
    department ref;

    @Autowired
    public employee(department ref,
        @Value("${employee.emp_id}") int emp_id,
        @Value("${employee.name}") String name,
        @Value("${employee.age}") int age
    ) {
        this.emp_id = emp_id;
        this.name = name;
        this.age = age;
        this.ref = ref;
    }

    void office() {
        System.out.println("The id of the employee is " + emp_id);
        System.out.println("The name of the Employee is " + name);
        System.out.println("The age of the Employee is " + age);
        ref.dd();
    }
    
}


