package com.abc.mm.repository;

import com.abc.mm.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByFullnameOrEmail(String username, String email);

    boolean existsUserByEmail(String email);
}
