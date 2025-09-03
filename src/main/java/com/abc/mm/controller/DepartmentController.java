package com.abc.mm.controller;

import com.abc.mm.payload.ApiResponse;
import com.abc.mm.payload.DepartmentDto;
import com.abc.mm.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createNewDepartment(@Valid @RequestBody DepartmentDto dto) {
        return new ResponseEntity<>(departmentService.createNewDepartment(dto), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDto>> updateDepartment(@Valid @RequestBody DepartmentDto dto) {
            return new ResponseEntity<>(departmentService.getAllDepartments(),HttpStatus.OK);
    }

}
