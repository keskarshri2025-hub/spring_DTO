package com.hcl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.pojo.Employee;
import com.hcl.pojo.EmployeeService;
import com.hcl.pojo.Location;
import com.hcl.pojo.LocationService;
import com.hcl.pojo.Person;
import com.hcl.pojo.PersonService;



@RestController
public class MyController {
	
	@Autowired
	PersonService personservice;
	@Autowired
	EmployeeService empservice;
	
	@Autowired
	LocationService locationservice;
	
	@GetMapping("/home")
	public String firstpage()
	{
		return " this s the home of srk";
	} 
	
	@PostMapping("/addPerson")
	public void addPerson(@RequestBody Person person)
	{
		personservice.addPerson(person);
		
	}
	
	@PostMapping("/addLocation")
	public void addLocation(@RequestBody Location location)
	{
		
		locationservice.addLocation(location);
		
	}
	
	@CrossOrigin(origins ="http://localhost:3000")
	@GetMapping("/addEmplo")
	public void addEmplo(int id,String name,int age,String address,Double salary)
	{
		Employee e1=new Employee(id, name, age, address, salary);
		empservice.AddEmplo(e1);
		
	}
	
	@CrossOrigin(origins="http://localhost:3000")
	@GetMapping("/getAllEmp") // https://localhost:
	public List<Employee> getAllEmployee()
	{
		return empservice.getEmplo();
		
	}
	
	@PostMapping("/addEmpPost")
	public void addEmpPost(@RequestBody Employee emp)
	{
		empservice.AddEmplo(emp);
	}

}
