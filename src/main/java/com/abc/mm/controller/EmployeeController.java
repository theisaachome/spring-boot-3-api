package com.abc.mm.controller;

import com.abc.mm.payload.EmployeeRequest;
import com.abc.mm.service.EmployeeService;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<String> enterNewEmployee(@RequestBody EmployeeRequest dto) {
        log.info("Entering new employee request");
        var result = employeeService.addNewEmployee(dto);
        return  new ResponseEntity<>("New Employee Added",HttpStatus.OK);
    }
}
