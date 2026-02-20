package com.Techzmatrix.Website.Repository;

import com.Techzmatrix.Website.entity.Employee;
import com.Techzmatrix.Website.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByUser(User user);
}
