package org.sun.jpastudy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.sun.jpastudy.entity.Department;
import org.sun.jpastudy.entity.Employee;
import org.sun.jpastudy.service.DepartmentService;
import org.sun.jpastudy.service.EmployeeService;

@SpringBootTest
class JpaStudyApplicationTests {

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private EmployeeService employeeService;

    /**
     * 创建一个部门
     */
    @Test
    public void createDepartment() {
        Department department = new Department();
        department.setName("IT");
        department.setDescription("Information Technology");


        Department createdDepartment = departmentService.createDepartment(department);

        System.out.println("Created Department: " + createdDepartment);
    }

    /**
     * 创建十个员工
     */
    @Test
    public void createEmployees() {
        for (int i = 1; i <= 10; i++) {
            Department department = new Department();
            department.setId(1L);

            Employee employee = new Employee();
            employee.setFirstName("Employee " + i);
            employee.setLastName("LastName " + i);
            employee.setEmail("employee" + i + "@example.com");
            employee.setPosition("Position " + i);
            employee.setSalary(5000.0 + i);
            employee.setHireDate(java.time.LocalDate.now());
            employee.setDepartment(department);
            Employee createdEmployee = employeeService.createEmployee(employee);
            System.out.println("Created Employee: " + createdEmployee);
        }
    }

}
