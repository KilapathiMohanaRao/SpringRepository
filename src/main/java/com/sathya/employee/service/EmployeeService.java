package com.sathya.employee.service;


import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.sathya.employee.exception.EmployeeNotFoundException;
import com.sathya.employee.model.Employee;
import com.sathya.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {


	@Autowired
	EmployeeRepository employeeRepository ;

	
	public Employee SaveEmployeeData(Employee employee)
	{
		//Employee department is not equal to HR or developer or test
		if (employee.getDept() == null ||
	            !(employee.getDept().equalsIgnoreCase("HR") || employee.getDept().equalsIgnoreCase("Dev"))
	            ||(employee.getDept().equalsIgnoreCase("Test"))) {
	            throw new EmployeeNotFoundException("Dept is not valid");
	        }
		
		//  Name must start with a capital letter (auto-fix instead of exception)
		if (employee.getDept() != null && !employee.getDept().isEmpty()) {
		    String dep = employee.getDept();
		    employee.setDept(dep.substring(0, 1).toUpperCase() + dep.substring(1));
		}
       
		//  Salary > 30k → add 10% bonus
        if (employee.getSalary() > 30000) {
            double bonus = employee.getSalary() * 0.10;
            employee.setSalary(employee.getSalary() + bonus);
        }
		
      //  Calculate PF (5%)
        double pf = employee.getSalary() * 0.05;
        employee.setSalary(employee.getSalary()-pf);
        
     //  Calculate Tax (30%)
        double tax = employee.getSalary() * 0.30;
        employee.setSalary(employee.getSalary()-tax);
        
     //  Gender normalization
        if (employee.getGender().equalsIgnoreCase("Male")) {
            employee.setGender("M");
        } else if (employee.getGender().equalsIgnoreCase("Female") ){
            employee.setGender("F");
        }
        
        
        
		return employeeRepository.save(employee);
	}
//*************************** Get All Employees****************
	public List<Employee> geAllEmps() {
		
		List<Employee> emps = employeeRepository.findAll();
		return emps;

	}
//*****************************Get Id With Employee************************
	public Employee getEmpById(Long id) {
		
		Optional<Employee> optionalemp = employeeRepository.findById(id);
		
		return optionalemp.orElseThrow(()-> new EmployeeNotFoundException("Employee Not Found"));
	}
//****************************Delete By Id*********************************

	public void deleteByid(Long id) {
		
		if(employeeRepository.existsById(id))	
		{
			employeeRepository.deleteById(id);
		}else {
			throw new EmployeeNotFoundException("No Data Present" + id);
		}
		
		
	}
//***************************Update Object Employee ****************************

	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		    Employee existemployee = optionalEmployee.orElseThrow(()-> new EmployeeNotFoundException("Employee Not Found with id "+id));
		    
		    existemployee.setName(updateEmployeeDetails.getName());
		    existemployee.setDept(updateEmployeeDetails.getDept());
		    existemployee.setGender(updateEmployeeDetails.getGender());
		    existemployee.setSalary(updateEmployeeDetails.getSalary());  
		    return employeeRepository.save(existemployee);
	}
//******************************Update Specific Object Details****************

	public Employee specificUpdate(Long id, Map<String,Object> updateEmp) {
	Optional<Employee> optionalemp = employeeRepository.findById(id);
	Employee existemployee = optionalemp.orElseThrow(()->new EmployeeNotFoundException("Employee Not Found With id" + id));
	
	updateEmp.forEach((k,v)-> {
		switch(k)
		{
		case"name":existemployee.setName((String) v);
		break;
		case"gender":existemployee.setGender((String)v);
		break;
		case"dept":existemployee.setDept((String)v);
		break;
		case"salary":existemployee.setSalary((Double) v);
		break;
		default:   throw new IllegalArgumentException("Not Found Employee");
		}
	}
	);
	return existemployee;
	}
//****************************SaveAll Employees**************************

	public List<Employee> saveAllEmployeeData(List<Employee> employees) {
		List<Employee> existemployee = employeeRepository.saveAll(employees);
		return existemployee;
		
	}
//**************************Count Employees************************

	public Long countemp() {
		Long emp =  employeeRepository.count();
		return emp;
		
	}
//**************************Delete All Employees*******************

	public void deleteAllEmployee() {
		employeeRepository.deleteAll();	
	}

}
