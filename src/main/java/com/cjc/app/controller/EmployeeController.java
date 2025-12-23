package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Employee;
import com.cjc.app.service.EmployeeService;

@RestController
@RequestMapping(value = "/api")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	// POST : http://localhost:9000/api/addEmployee

	@PostMapping(value = "/addEmployee", produces = { "application/xml", "application/json" }, consumes = {
			"application/xml", "application/json" })
	public Employee addEmployee(@RequestBody Employee employee) {
		System.out.println("In Controller Layer :" + employee);
		Employee dbEmployee = employeeService.saveEmployee(employee);
		return dbEmployee;
	}

	// Path parameters
	// GET : http://localhost:9000/api/getEmployee/2
	@GetMapping(value = "/getEmployee/{id}", produces = { "application/xml", "application/json" })
	public Employee getEmployee(@PathVariable("id") int id) {

		System.out.println("fetching data for Employee Id : " + id);
		Employee dbEmployee = employeeService.getEmployee(id);
		return dbEmployee;
	}

	// GET :http://localhost:9000/api/getEmployees

	@GetMapping(value = "/getEmployees")
	public List<Employee> getAllEmployee() {
		List<Employee> empList = employeeService.getAllEmployee();
		return empList;
	}
	
	
	//GetAll For XML
	
	

}
