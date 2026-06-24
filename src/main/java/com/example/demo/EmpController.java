package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class EmpController 
{
	@Autowired
	private EmpService service;
	@GetMapping("/")
	public String home() {
		return "Home";
	}
	@GetMapping("/employees/get")
	public String display(Model model)
	{
		model.addAttribute("Employee",service.getEmployees());
		return "Read";
	}
	@GetMapping("/employees/create")
	public String create(Model model)
	{
		model.addAttribute("Employee",new Employee());
		return "Create";
	}
	@PostMapping("/employees/save")
	public String  saveData(@ModelAttribute Employee emp)
	{
		service.saveEmployee(emp);
		return "Home";
	}
	
	@PostMapping("/employees/update")
	public String updateEmployee(@RequestParam int eid,@RequestParam String Name,@RequestParam double sal) {
	    Employee emp = new Employee();
	    emp.setName(Name);
	    emp.setSal(sal);
	    service.updateEmp(eid, emp);
	    return "Home";   
	}

	@PostMapping("/employees/delete")
	public String deleteEmployee(@RequestParam int eid) {
	    service.delete(eid);
	    return "Home";  
	}

	@GetMapping("/employees/update")
	public String showUpdate() {
	    return "Update";
	}

	@GetMapping("/employees/delete")
	public String showDelete() {
	    return "Delete";
	}
}
