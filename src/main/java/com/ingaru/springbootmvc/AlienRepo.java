package com.ingaru.springbootmvc;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ingaru.springbootmvc.model.Alien;

public interface AlienRepo extends JpaRepository<Alien, Integer> {
	

}
