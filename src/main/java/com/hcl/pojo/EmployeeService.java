package com.hcl.pojo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepo repo;
	
	public void AddEmplo(Employee employee)
	{
		repo.save(employee);
		
	}
	
	public List<Employee> getEmplo()
	{
		return repo.findAll();
	}
	
	public void deleteEmplo(Employee employee)
	{
		repo.delete(employee);
	}
	
	public void  deletebyId(int id)
	{
		 repo.deleteById(id);
	}
	

}
