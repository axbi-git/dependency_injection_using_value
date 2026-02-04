package com.example.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DependencyConstructorValueApplication {

    public static void main(String[] args) {
        ApplicationContext st =
                SpringApplication.run(DependencyConstructorValueApplication.class, args);

        employee em = st.getBean(employee.class);
        em.office();
   
    }
}
