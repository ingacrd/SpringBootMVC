package com.ingaru.springbootmvc;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ingaru.springbootmvc.model.Alien;

@Controller
public class AlienController {
	@Autowired
	AlienRepo repo;
	
	//@GetMapping("aliens")
	@GetMapping(path="aliens", produces= {"application/xml"})
	@ResponseBody
	public List<Alien> getAliens() {
		 
		 
		List<Alien> aliens =  repo.findAll();
		return aliens;
	}
	
	@GetMapping("alien/{aid}")
	@ResponseBody
	public Alien getAlien(@PathVariable("aid") int aid) {
		Alien alien = repo.findById(aid).orElse(new Alien(0,""));
		return alien;
	}
	
	@PostMapping("alien")
	@ResponseBody
	public Alien addAlien(Alien alien) {
		repo.save(alien);
		return alien;
	}

}
