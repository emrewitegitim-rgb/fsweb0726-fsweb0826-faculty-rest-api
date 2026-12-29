package com.workintech.faculty.service;

import com.workintech.faculty.dto.request.DepartmentRequest;
import com.workintech.faculty.entity.Department;
import com.workintech.faculty.exception.FacultyException;
import com.workintech.faculty.repository.DepartmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Department createDepartment(DepartmentRequest request) {
        if(departmentRepository.existsByName(request.name())){
            throw new FacultyException(
                    "Department name already exists!",
                    HttpStatus.BAD_REQUEST
            );
        }

        if(departmentRepository.existsByCode(request.code())){
            throw new FacultyException(
                    "Department code already exists!",
                    HttpStatus.BAD_REQUEST
            );
        }

        Department department = new Department();
        department.setName(request.name());
        department.setCode(request.code());
        department.setDescription(request.description());
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(()-> new FacultyException(
                                                "Department not found this id: " + id,
                                             HttpStatus.NOT_FOUND)
                );
    }

    @Override
    public Department updateDepartment(Long id, DepartmentRequest request) {
        Department department = getDepartmentById(id);

        if(departmentRepository.existsByName(request.name())){
            throw new FacultyException(
                    "Department name already exists!",
                    HttpStatus.BAD_REQUEST
            );
        }

        if(departmentRepository.existsByCode(request.code())){
            throw new FacultyException(
                    "Department code already exists!",
                    HttpStatus.BAD_REQUEST
            );
        }

        department.setName(request.name());
        department.setCode(request.code());
        department.setDescription(request.description());

        return departmentRepository.save(department);
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department = getDepartmentById(id);
        departmentRepository.delete(department);
    }
}
