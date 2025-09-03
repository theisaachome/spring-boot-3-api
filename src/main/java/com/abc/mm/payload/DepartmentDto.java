package com.abc.mm.payload;

public record DepartmentDto(
        Long id,
        String name,
        String code,
        String description
) {
}
