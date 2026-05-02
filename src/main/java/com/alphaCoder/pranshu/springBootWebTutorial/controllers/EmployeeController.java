package com.alphaCoder.pranshu.springBootWebTutorial.controllers;

import com.alphaCoder.pranshu.springBootWebTutorial.dto.EmployeeDTO;
import com.alphaCoder.pranshu.springBootWebTutorial.entities.EmployeeEntity;
import com.alphaCoder.pranshu.springBootWebTutorial.exceptions.ResourceNotFoundException;
import com.alphaCoder.pranshu.springBootWebTutorial.repositories.EmployeeRepository;
import com.alphaCoder.pranshu.springBootWebTutorial.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeById(id);
        return employeeDTO
                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("No Employee Found"));

    }

    @GetMapping
    public String getEmployee(@RequestParam(required = false, name = "employeeId") Long id,
                              @RequestParam(required = false) String name) {
        return "This is user " + name + " ( " + id + " )";
    }

    @PostMapping(path = "createEmployee")
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody @Valid EmployeeDTO employee) {
        EmployeeDTO employeeDTO = employeeService.createEmployee(employee);
        return new ResponseEntity<>(employeeDTO, HttpStatus.CREATED);
    }

    @PutMapping(path = "updateEmployee/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO employee, @PathVariable Long employeeId) {
        return ResponseEntity.ok(employeeService.updateEmployeeById(employee, employeeId));
    }

    @DeleteMapping(path = "deleteEmployee/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long employeeId) {
        boolean gotDeleted = employeeService.deleteEmployeeById(employeeId);
        if(gotDeleted)
            return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

    @PatchMapping(path = "updatePartialEmployee/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@RequestBody Map<String, Object> updates, @PathVariable Long employeeId) {
        EmployeeDTO updatedEmployee = employeeService.updatePartialEmployeeById(updates, employeeId);
        if(updatedEmployee == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updatedEmployee);
    }
}
