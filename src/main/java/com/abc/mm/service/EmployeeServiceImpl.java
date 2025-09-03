package com.abc.mm.service;

import com.abc.mm.entity.Employee;
import com.abc.mm.exception.ResourceAlreadyExistException;
import com.abc.mm.exception.ResourceNotFoundException;
import com.abc.mm.payload.ApiListResponse;
import com.abc.mm.payload.ApiResponse;
import com.abc.mm.payload.EmployeeRequest;
import com.abc.mm.payload.EmployeeResponse;
import com.abc.mm.repository.DepartmentRepository;
import com.abc.mm.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }
    @Override
    public ApiResponse addNewEmployee(EmployeeRequest dto) {
        var department = departmentRepository.findById(dto.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department" ,"ID",dto.departmentId()));

        // find employee by email
        var emp = employeeRepository.findByFullnameOrEmail(dto.fullname(), dto.email());
        if (emp.isPresent()) {
            throw new ResourceAlreadyExistException("Employee already exist");
        }
        var newEmployee = Employee.builder()
                .fullname(dto.fullname())
                .email(dto.email())
                .addressLine(dto.addressLine())
                .phone(dto.phone())
                .build();
        newEmployee.setDepartment(department);
        employeeRepository.save(newEmployee);
        return new ApiResponse("success", LocalDateTime.now(),"New Employee Added");
    }

    @Override
    public ApiResponse updateEmployee(Long employeeId,EmployeeRequest dto) {
        var existingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee" ,"ID",employeeId));
        existingEmployee.setFullname(dto.fullname());
        existingEmployee.setEmail(dto.email());
        existingEmployee.setAddressLine(dto.addressLine());
        existingEmployee.setPhone(dto.phone());
        employeeRepository.save(existingEmployee);
        return new ApiResponse("success", LocalDateTime.now(),"Resource Updated");
    }

    @Override
    public ApiResponse deleteEmployee(Long employeeId) {
        var existingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee" ,"ID",employeeId));
        employeeRepository.delete(existingEmployee);
        return new ApiResponse("success", LocalDateTime.now(),"Resource Updated");
    }

    @Override
    public ApiResponse getEmployeeById(Long employeeId) {
        var existingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee" ,"ID",employeeId));
        return new ApiResponse("success", LocalDateTime.now(),existingEmployee);
    }

    @Override
    public ApiListResponse<EmployeeResponse> getAllEmployee(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort =sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo,pageSize,sort);
        Page<Employee> employeePage = employeeRepository.findAll(pageable);
        List<Employee> employeeList = employeePage.getContent();
        List<EmployeeResponse> contents= employeeList.stream().map(this::mapToEmployeeResponse).collect(Collectors.toList());
        return new ApiListResponse<>(
                contents,
                employeePage.getNumber(),
                employeePage.getSize(),
                employeePage.getTotalElements(),
                employeePage.getTotalPages(),
                employeePage.isLast()
                );
    }

    private EmployeeResponse mapToEmployeeResponse(Employee entity){
        return new EmployeeResponse(
                entity.getId(),
                entity.getFullname(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getAddressLine(),
                entity.getDepartment()
        );
    }
}
