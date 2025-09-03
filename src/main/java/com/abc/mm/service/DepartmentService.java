package com.abc.mm.service;

import com.abc.mm.payload.ApiResponse;
import com.abc.mm.payload.DepartmentDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface DepartmentService {

    ApiResponse createNewDepartment(DepartmentDto dto);
    List<DepartmentDto> getAllDepartments();

}
