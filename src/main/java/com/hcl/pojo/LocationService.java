package com.hcl.pojo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LocationService {
	
	@Autowired
	LocationRepo repo;
	
	public void addLocation(Location location)
	{
		repo.save(location);
		
	}
	

}
