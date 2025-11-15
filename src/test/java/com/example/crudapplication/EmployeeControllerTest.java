package com.example.crudapplication;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmployeeControllerTest {

    @Autowired
    EmployeeRepository repository;

    @Test
    void testAddEmployee() {
        Employee e = new Employee("Test");
        Employee saved = repository.save(e);
        assertNotNull(saved.getId());
    }
}
