package org.sun.jpastudy.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.sun.jpastudy.entity.Employee;
import org.sun.jpastudy.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {

  private final EmployeeRepository employeeRepository;

  // 查询所有员工
  public List<Employee> getAllEmployees() {
    return employeeRepository.findAll();
  }

  // 根据ID查询员工
  @Transactional(readOnly = true)
  public Optional<Employee> getEmployeeById(Long id) {
    return employeeRepository.findById(id);
  }

  // 创建员工
  public Employee createEmployee(Employee employee) {
    return employeeRepository.save(employee);
  }

  // 更新员工
  public Employee updateEmployee(Long id, Employee employeeDetails) {
    Employee employee =
        employeeRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

    employee.setFirstName(employeeDetails.getFirstName());
    employee.setLastName(employeeDetails.getLastName());
    employee.setEmail(employeeDetails.getEmail());
    employee.setPosition(employeeDetails.getPosition());
    employee.setSalary(employeeDetails.getSalary());
    employee.setHireDate(employeeDetails.getHireDate());
    employee.setDepartment(employeeDetails.getDepartment());

    return employeeRepository.save(employee);
  }

  // 删除员工
  public void deleteEmployee(Long id) {
    Employee employee =
        employeeRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

    employeeRepository.delete(employee);
  }

  // 搜索员工
  public List<Employee> searchEmployees(String name) {
    return employeeRepository.findByFirstNameContainingOrLastNameContaining(name, name);
  }

  // 根据部门ID查询员工
  public List<Employee> getEmployeesByDepartmentId(Long departmentId) {
    return employeeRepository.findByDepartmentId(departmentId);
  }

  // 获取员工及其部门信息
  public Employee getEmployeeWithDepartment(Long id) {
    return employeeRepository.findEmployeeWithDepartment(id);
  }
}
