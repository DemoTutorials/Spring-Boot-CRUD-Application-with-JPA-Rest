package com.employee.repository;

import com.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    boolean existsByEmpEmailOrContactNoAndIsDeletedFalse(String empEmail, String contactNo);

    List<Employee> findAllByIsDeletedFalse();

    Optional<Employee> findByIdAndIsDeletedFalse(Long id);

    Employee findByEmpNameAndEmpEmailAndIsDeletedFalse(String name, String email);

    List<Employee> findByEmpNameOrEmpEmailAndIsDeletedFalse(String name, String email);

    List<Employee> findByEmpNameIgnoreCaseAndIsDeletedFalse(String name);

    List<Employee> findByEmpNameContainingAndIsDeletedFalse(String name);

    List<Employee> findAllAndIsDeletedFalseByOrderByEmpNameDesc();

    List<Employee> findFirst3AndIsDeletedFalseByOrderByBirthDateDesc();

    List<Employee> findTop4AndIsDeletedFalseByOrderByBirthDateAsc();

    List<Employee> findByEmpNameLikeAndIsDeletedFalse(String name);

    @Query("SELECT DISTINCT e.bloodGroup FROM Employee e WHERE e.isDeleted = false")
    List<String> findDistinctBloodGroupByAndIsDeletedFalse();

    List<Employee> findByBirthDateAfterAndIsDeletedFalse(LocalDate birthDate);

    List<Employee> findByBirthDateBeforeAndIsDeletedFalse(LocalDate birthDate);

    List<Employee> findByBirthDateBetweenAndIsDeletedFalse(LocalDate startDate, LocalDate endDate);

    List<Employee> findByEmpNameInAndIsDeletedFalse(List<String> name);

    List<Employee> findByEmpNameNotInAndIsDeletedFalse(List<String> names);

    List<Employee> findByBirthDateInAndIsDeletedFalse(List<LocalDate> birthDate);

    List<Employee> findByBirthDateNotInAndIsDeletedFalse(List<LocalDate> dates);
}
