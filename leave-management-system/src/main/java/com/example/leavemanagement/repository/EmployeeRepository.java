package com.example.leavemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.leavemanagement.model.Employee;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartmentId(Long departmentId);

}
