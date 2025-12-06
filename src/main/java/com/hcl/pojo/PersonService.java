package com.hcl.pojo;
//package com.hcl.dto;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonService {
	@Autowired
	PersonRepo repo;
	
	public void addPerson(Person person)
	{
		repo.save(person);
	}
	public List<PersonLocationDTO> getAllUsersLocation()
	{
		
		return repo.findAll().stream().map(this::covertEntityToDto).collect(Collectors.toList());
				
				 
		
	}
	
	private PersonLocationDTO covertEntityToDto(Person person)
	{
		PersonLocationDTO personlocationdto=new PersonLocationDTO();
		
		personlocationdto.setPersonId(person.getId());
		personlocationdto.setEmail(person.getEmail());
		personlocationdto.setPlace(person.getLocation().getPlace());
		personlocationdto.setLatitude(person.getLocation().getLatitude());
		personlocationdto.setLongitude(person.getLocation().getLongitude());
		
		return personlocationdto;
		 
		 
		 
	}

}
