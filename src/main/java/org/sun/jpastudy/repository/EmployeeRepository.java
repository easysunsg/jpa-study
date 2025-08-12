package org.sun.jpastudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.sun.jpastudy.entity.Employee;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
  List<Employee> findByFirstNameContainingOrLastNameContaining(String firstName, String lastName);

  List<Employee> findByDepartmentId(Long departmentId);

  @Query("SELECT e FROM Employee e JOIN FETCH e.department WHERE e.id = :id")
  Employee findEmployeeWithDepartment(@Param("id") Long id);
}
