package com.abc.mm.service;
import com.abc.mm.entity.Department;
import com.abc.mm.payload.ApiResponse;
import com.abc.mm.payload.DepartmentDto;
import com.abc.mm.repository.DepartmentRepository;
import org.springframework.cache.annotation.Cacheable;
import lombok.extern.log4j.Log4j2;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Log4j2
@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public ApiResponse createNewDepartment(DepartmentDto dto) {
        var newDepartment = Department.builder()
                .name(dto.name())
                .description(dto.description())
                .code(dto.code())
                .build();
        var savedDepartment = departmentRepository.save(newDepartment);
        return new ApiResponse("success", LocalDateTime.now(),"New Resource Added");
    }
    @Override
    @Cacheable("departments")
    public List<DepartmentDto> getAllDepartments() {
        log.info("Fetching departments from DB..."); // debug
        return departmentRepository.findAll()
                .stream()
                .map(dept -> new DepartmentDto(
                        dept.getId(),
                        dept.getName(),
                        dept.getCode(),
                        dept.getDescription()
                ))
                .toList();
    }

    @CacheEvict(value = "departments", allEntries = true)
    public void clearDepartmentsCache() {
       log.info("Departments cache cleared.");
    }

}
