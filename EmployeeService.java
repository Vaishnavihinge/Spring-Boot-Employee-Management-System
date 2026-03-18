package com.ems.service;

import com.ems.entity.Employee;
import com.ems.exception.ResourceNotFoundException;
import com.ems.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository repository;
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee createEmployee(Employee emp){
        logger.info("Creating employee: {}", emp.getName());
        return repository.save(emp);
    }

    public List<Employee> getAllEmployees(){
        logger.debug("Fetching All Employees");
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return repository.findById(id).orElseThrow(() -> {
            logger.error("Employee not found with ID: {}", id);
            return new ResourceNotFoundException("Employee Not Fund");
        });
    }

    public void deleteEmployee(Long id){
        logger.warn("Deleting employee with ID: {}", id);
        repository.deleteById(id);
    }
}
