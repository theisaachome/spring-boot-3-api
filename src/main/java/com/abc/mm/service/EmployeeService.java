package com.abc.mm.service;
import com.abc.mm.payload.ApiListResponse;
import com.abc.mm.payload.ApiResponse;
import com.abc.mm.payload.EmployeeRequest;
import com.abc.mm.payload.EmployeeResponse;

public interface EmployeeService {

    ApiResponse addNewEmployee(EmployeeRequest dto);
    ApiResponse updateEmployee(Long employeeId,EmployeeRequest dto);
    ApiResponse deleteEmployee(Long employeeId);
    ApiResponse getEmployeeById(Long employeeId);

    ApiListResponse<EmployeeResponse> getAllEmployee(int pageNo, int pageSize, String sortBy, String sortDir);
}
