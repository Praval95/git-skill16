package com.example.leavemanagement.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.leavemanagement.repository.DepartmentRepository;
import com.example.leavemanagement.model.Department;
import com.example.leavemanagement.exception.ResourceNotFoundException;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department details) {
        Department department = getDepartmentById(id);
        department.setName(details.getName());
        department.setDescription(details.getDescription());
        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        Department department = getDepartmentById(id);
        departmentRepository.delete(department);
    }
}
