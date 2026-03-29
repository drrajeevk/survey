package com.virtuoso.survey.service;

import com.virtuoso.survey.model.Employee;
import com.virtuoso.survey.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.List;


@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Page<Employee> fetchEmployeesSortedByFields(Pageable pageable) {
            return employeeRepository.findAll(pageable);
    }

    public Page<Employee> findAll(Pageable pageable) {
        return employeeRepository.findAll(pageable);

    }

    public Double getAverageAge() {

        List<Employee>  allEmployees = employeeRepository.findAll();
        LocalDate today = LocalDate.now();
        return allEmployees.stream().map(emp -> LocalDate.ofInstant(emp.getBirthdate().toInstant(), ZoneId.systemDefault())).mapToInt(birthDate -> Period.between(birthDate, today).getYears())
                .average()
                .orElse(0.0);

    }
}
