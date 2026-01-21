package com.employee.service;

import com.employee.dto.EmployeeRequestDTO;
import com.employee.dto.EmployeeResponseDTO;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface EmployeeService {
    EmployeeResponseDTO create(EmployeeRequestDTO employeeRequestDTO);

    List<EmployeeResponseDTO> getAll();

    EmployeeResponseDTO getById(Long id);

    EmployeeResponseDTO update(Long id, EmployeeRequestDTO employeeRequestDTO);

    void delete(Long id);

    EmployeeResponseDTO patchUpdate(Long id, Map<String, Object> updates);

    EmployeeResponseDTO getEmployeeByNameAndEmail(String name, String email);

    List<EmployeeResponseDTO> getEmployeeByNameOrEmail(String name, String email);

    List<EmployeeResponseDTO> getEmployeeByNameIgnoreCase(String name);

    List<EmployeeResponseDTO> getEmployeeByNameContaining(String name);

    List<EmployeeResponseDTO> getAllEmployeeByOrderByNameDesc();

    List<EmployeeResponseDTO> getFirst3EmployeeByOrderByBirthDateDesc();

    List<EmployeeResponseDTO> getTop4EmployeeByOrderByBirthDateAsc();

    List<EmployeeResponseDTO> getEmployeeByNameLike(String name);

    List<String> getDistinctByBloodGroup();

    List<EmployeeResponseDTO> getEmployeeBirthDateAfter(LocalDate birthDate);

    List<EmployeeResponseDTO> getEmployeeBirthDateBefore(LocalDate birthDate);

    List<EmployeeResponseDTO> getEmpBirthDateBefore(String birthDate);

    List<EmployeeResponseDTO> getEmpBirthDateAfter(String birthDate);

    List<EmployeeResponseDTO> getEmployeeBirthDateBetween(LocalDate startDate, LocalDate endDate);

    List<EmployeeResponseDTO> getEmpBirthDateBetween(String startDate, String endDate);

    List<EmployeeResponseDTO> getEmployeeByNameIn(String name);

    List<EmployeeResponseDTO> getEmployeeByNameNotIn(String name);

    List<EmployeeResponseDTO> getEmployeeByBirthDateIn(String birthDate);

    List<EmployeeResponseDTO> getEmployeeByBirthDateNotIn(String birthDate);
}
