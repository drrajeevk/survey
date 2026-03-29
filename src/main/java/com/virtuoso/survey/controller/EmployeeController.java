package com.virtuoso.survey.controller;

import com.virtuoso.survey.model.Employee;
import com.virtuoso.survey.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/survey")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/sortbyfields/{pageNo}/{pageSize}")
    public Page<Employee> getEmployeesSortedByFields(@PathVariable int pageNo, @PathVariable int pageSize,
                                       @RequestParam Map<String, String> sortFieldsMap) {
        Sort sort = null;
        if (sortFieldsMap != null && !sortFieldsMap.isEmpty()) {

            for (Map.Entry<String, String> entry : sortFieldsMap.entrySet()) {
                String field = entry.getKey();
                String sortDir = entry.getValue();

                if (sort == null) {
                    if (sortDir.equalsIgnoreCase("ASC")) {
                        sort = Sort.by(field).ascending();
                    } else {
                        sort = Sort.by(field).descending();
                    }
                } else {
                    Sort nextSort = null;
                    if (sortDir.equalsIgnoreCase("ASC")) {
                        nextSort = Sort.by(field).ascending();
                    } else {
                        nextSort = Sort.by(field).descending();
                    }

                    sort = sort.and(nextSort);
                }
            }
        }
        else{
            sort = Sort.by("id").ascending();
        }

        return employeeService.fetchEmployeesSortedByFields(PageRequest.of(pageNo,pageSize, sort));
    }


    @GetMapping ("/sortbyfield")
    public Page<Employee> getAllData(
            @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending) {

        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        return employeeService.findAll(pageable);
    }


    @GetMapping ("/averageAge")
    public Double getAverageAge(){
        return employeeService.getAverageAge();
    }
}
