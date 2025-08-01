package com.loan.repository;

import com.loan.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Map;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    @Query(value = "SELECT e.employee_id, e.name, e.email, e.salary, e.branch_id FROM employee e", nativeQuery = true)
    List<Map<String, Object>> findAllEmployeeTable();
}
