package com.ingaru.springbootmvc;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ingaru.springbootmvc.model.Alien;

public interface AlienRepo extends JpaRepository<Alien, Integer> {

	List<Alien> findByAname(String aname); //Query DSL (Domain Specific Language)
	List<Alien> findByAnameOrderByAid(String aname); //Query DSL (Domain Specific Language)
	List<Alien> findByAnameOrderByAidDesc(String aname); //Query DSL (Domain Specific Language)
	
	
	

}
