package com.sathya.employee.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.employee.model.Employee;
import com.sathya.employee.repository.EmployeeRepository;
import com.sathya.employee.service.EmployeeService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    
	@Autowired
	EmployeeService employeeservice;

    
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee (@RequestBody  @Valid Employee employee)
	{
		Employee savedEmp = employeeservice.SaveEmployeeData(employee);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				             .header("info", "Data Saved Succesfully")
				             .body(savedEmp);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Employee>>getEmployees(){
		
		List<Employee> employees = employeeservice.geAllEmps();
		
		return ResponseEntity.status(HttpStatus.OK)
				             .header("info", "Data Retrived Succesfully")
				             .body(employees);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id)
	{
		Employee employee = employeeservice.getEmpById(id);
		
		return ResponseEntity.ok(employee);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable("id") Long id)
	{
		
		employeeservice.deleteByid(id);
		
		return ResponseEntity.noContent().build();
	}
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployeeDetails(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails)
	{
		Employee employee = employeeservice.updateEmployeeById(id,updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "data Update Successfully")
				.body(employee);
	}
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> specificUpdateEmployeeDetails(@PathVariable("id") Long id, @RequestBody Map<String,Object> upadateemployes)
	{
		Employee employee = employeeservice.specificUpdate(id,upadateemployes);
		return ResponseEntity.status(HttpStatus.OK)
				.header("info","specific Data Updated")
				.body(employee);
	}
	@PostMapping("/saveAll")
	public ResponseEntity<List<Employee>> saveAllEmployees(@RequestBody List<Employee> employees)
	{
		List<Employee> savedEmployees = employeeservice.saveAllEmployeeData(employees);
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "All Employee Saved Successfully")
				.body(savedEmployees);
	}
	@GetMapping("/Count")
	public ResponseEntity<Long> EmployeeCount()
	{
	 Long emp =   employeeservice.countemp();
	 return  ResponseEntity.status(HttpStatus.OK)
			 .header("info", "Count The Employees")
			 .body(emp);
	}
	@DeleteMapping("/DeleteAll")
	public ResponseEntity<Void> deleteEmployee()
	{
	    employeeservice.deleteAllEmployee();
	    return ResponseEntity.noContent().build();
	}
	
}
