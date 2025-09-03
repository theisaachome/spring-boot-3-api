package com.abc.mm.payload;

import com.abc.mm.entity.Department;

public record EmployeeResponse(
        Long id,
        String fullname,
        String email,
        String phone,
        String addressLine,
        Department department
) {
}
