package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class EmpService {
	
	@Autowired
	private EmployRepo repo;

	public Employee saveEmployee(Employee emp)
	{
		return repo.save(emp);
	}
	
	public List<Employee> getEmployees()
	{
		return repo.findAll();
	}
	
	public Employee getEmployeeById(int eid)
	{
		return repo.findById(eid).get();
	}

	public Employee updateEmp(int eid,Employee emp) 
	{
        Employee e = getEmployeeById(eid); 
        e.setName(emp.getName());
       e.setSal(emp.getSal());
        return repo.save(emp);
    }
	public void delete(int eid)
	{
		repo.deleteById(eid);
	}
	    
}
