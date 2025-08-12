package org.sun.jpastudy.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.sun.jpastudy.entity.Department;
import org.sun.jpastudy.entity.Employee;
import org.sun.jpastudy.repository.DepartmentRepository;
import org.sun.jpastudy.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    // 查询所有部门
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // 根据ID查询部门
    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    // 创建部门
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // 更新部门
    public Department updateDepartment(Long id, Department departmentDetails) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        department.setName(departmentDetails.getName());
        department.setDescription(departmentDetails.getDescription());

        return departmentRepository.save(department);
    }

    // 删除部门
    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        // 删除部门前需要先删除或转移员工
        List<Employee> employees = department.getEmployees();
        if (employees != null) {
            for (Employee employee : employees) {
                employee.setDepartment(null);
                employeeRepository.save(employee);
            }
        }

        departmentRepository.delete(department);
    }

    // 根据名称搜索部门
    public List<Department> searchDepartments(String name) {
        return departmentRepository.findByNameContaining(name);
    }

    // 获取部门及其员工信息
    public Department getDepartmentWithEmployees(Long id) {
        return departmentRepository.findDepartmentWithEmployees(id);
    }
}