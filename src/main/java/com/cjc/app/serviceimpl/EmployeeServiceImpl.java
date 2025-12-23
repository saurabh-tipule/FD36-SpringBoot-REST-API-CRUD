package com.cjc.app.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Employee;
import com.cjc.app.repository.EmployeeRepository;
import com.cjc.app.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee saveEmployee(Employee employee) {
		System.out.println("In Service Layer :" + employee);
		Employee dbemployee = employeeRepository.save(employee);
		return dbemployee;
	}

	@Override
	public Employee getEmployee(int id) {

		if (employeeRepository.existsById(id)) {
			Employee dbEmployee = employeeRepository.findById(id).get();
			return dbEmployee;
		}

		return null;
	}
	
	@Override
	public List<Employee> getAllEmployee() {
		return employeeRepository.findAll();
	}

}
