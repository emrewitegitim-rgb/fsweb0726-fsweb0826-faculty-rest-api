package com.workintech.faculty.service;

import com.workintech.faculty.dto.request.DepartmentRequest;
import com.workintech.faculty.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department createDepartment(DepartmentRequest request);
    List<Department> getAllDepartments();
    Department getDepartmentById(Long id);
    Department updateDepartment(Long id, DepartmentRequest request);
    void deleteDepartment(Long id);
}
