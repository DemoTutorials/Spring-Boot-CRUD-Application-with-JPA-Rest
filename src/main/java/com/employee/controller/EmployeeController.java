package com.employee.controller;

import com.employee.dto.EmployeeRequestDTO;
import com.employee.dto.EmployeeResponseDTO;
import com.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> save(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(employeeRequestDTO));
    }

    // GET ALL Employees
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAll());
    }

    // GET By ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getById(id));
    }

    // UPDATE By ID
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> update(@PathVariable Long id,@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.update(id,employeeRequestDTO));
    }

    // DELETE By ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Specific Fields Update By ID
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> patchUpdate(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.patchUpdate(id,updates));
    }

    // JPA REST Queries

    // AND
    @GetMapping("/getEmployeeByNameAndEmail")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeByNameAndEmail(@RequestParam String name,@RequestParam String email){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByNameAndEmail(name,email));
    }

    // OR
    @GetMapping("/getEmployeeByNameOrEmail")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByNameOrEmail(@RequestParam String name,@RequestParam String email){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByNameOrEmail(name,email));
    }

    // IgnoreCase
    @GetMapping("/getEmployeeByNameIgnoreCase")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByNameIgnoreCase(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByNameIgnoreCase(name));
    }

    // Containing
    @GetMapping("/getEmployeeByNameContaining")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByNameContaining(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByNameContaining(name));
    }

    // Like
    @GetMapping("/getEmployeeByNameLike")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByNameLike(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByNameLike(name));
    }

    // In
    @GetMapping("/getEmployeeByNameIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByNameIn(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByNameIn(name));
    }

    // Not In
    @GetMapping("/getEmployeeByNameNotIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByNameNotIn(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByNameNotIn(name));
    }

    // In
    @GetMapping("/getEmployeeByBirthDateIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByBirthDateIn(@RequestParam String birthDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByBirthDateIn(birthDate));
    }

    // Not In
    @GetMapping("/getEmployeeByBirthDateNotIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeByBirthDateNotIn(@RequestParam String birthDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByBirthDateNotIn(birthDate));
    }

     //Distinct
    @GetMapping("/getDistinctByBloodGroup")
    public ResponseEntity<List<String>> getDistinctByBloodGroup(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getDistinctByBloodGroup());
    }

    // Get-All-Employees-OrderByName-Desc
    @GetMapping("/getAllEmployeeByOrderByNameDesc")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployeeByOrderByNameDesc(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAllEmployeeByOrderByNameDesc());
    }

    // Get-First3-Employees-OrderByBirthDate-Desc
    @GetMapping("/getFirst3EmployeeByOrderByBirthDateDesc")
    public ResponseEntity<List<EmployeeResponseDTO>> getFirst3EmployeeByOrderByBirthDateDesc(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getFirst3EmployeeByOrderByBirthDateDesc());
    }

    // Get-Top4-Employees-OrderByBirthDate-ASC
    @GetMapping("/getTop4EmployeeByOrderByBirthDateAsc")
    public ResponseEntity<List<EmployeeResponseDTO>> getTop4EmployeeByOrderByBirthDateAsc(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getTop4EmployeeByOrderByBirthDateAsc());
    }

    // Get-Employee-BirthDate-After
    @GetMapping("/getEmployeeBirthDateAfter")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeBirthDateAfter(@RequestParam LocalDate birthDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeBirthDateAfter(birthDate));
    }

    // Get-Employee-BirthDate-Before
    @GetMapping("/getEmployeeBirthDateBefore")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeBirthDateBefore(@RequestParam LocalDate birthDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeBirthDateBefore(birthDate));
    }

    // Get-Emp-BirthDate-After
    @GetMapping("/getEmpBirthDateAfter")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmpBirthDateAfter(@RequestParam String birthDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmpBirthDateAfter(birthDate));
    }

    // Get-Emp-BirthDate-Before
    @GetMapping("/getEmpBirthDateBefore")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmpBirthDateBefore(@RequestParam String birthDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmpBirthDateBefore(birthDate));
    }

    // Get-Employee-BirthDate-Between
    @GetMapping("/getEmployeeBirthDateBetween")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeeBirthDateBetween(@RequestParam LocalDate startDate, @RequestParam LocalDate endDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeBirthDateBetween(startDate,endDate));
    }

    // Get-Employee-BirthDate-Between
    @GetMapping("/getEmpBirthDateBetween")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmpBirthDateBetween(@RequestParam String startDate, @RequestParam String endDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmpBirthDateBetween(startDate,endDate));
    }

}
