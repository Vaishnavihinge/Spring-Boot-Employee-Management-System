package com.ems.controller;

import com.ems.entity.Employee;
import com.ems.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees1")
public class EmployeeController {

    private final static Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee create(@RequestBody Employee emp) {
        logger.info("API call: Create Employee");
        return service.createEmployee(emp);
    }

    @GetMapping
    public List<Employee> getAll(){
        logger.info("API call: Get All Employees");
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id){
        logger.info("API call: Get Employee By ID");
        return service.getEmployeeById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        logger.info("API call: Delete Employee");
        service.deleteEmployee(id);
    }
}
