package com.ingaru.springbootmvc;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ingaru.springbootmvc.model.Alien;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	@Autowired
	AlienRepo repo;
	

	@ModelAttribute
	public void modelData(Model m) {
		m.addAttribute("name", "Aliens");
			
	}
	
	@RequestMapping("/")
	public String home() {
		return "index.jsp";
	}
	
	@GetMapping("getAliens")
	public String getAliens(Model m) {
		
		m.addAttribute("result",repo.findAll());
		return "showAliens.jsp";
	}
	
	@GetMapping("getAlien")
	public String getAlien(@RequestParam int aid,Model m) {
		
		m.addAttribute("result",repo.getOne(aid));
		return "showAliens.jsp";
	}
	
	@GetMapping("getAlienByName")
	public String getAlien(@RequestParam String aname,Model m) {
		
		//m.addAttribute("result",repo.findByAname(aname));
		//m.addAttribute("result",repo.findByAnameOrderByAid(aname));
		//m.addAttribute("result",repo.findByAnameOrderByAidDesc(aname));
		m.addAttribute("result",repo.find(aname));
		
		
		return "showAliens.jsp";
	}

	//@RequestMapping(value="addAlien", method=RequestMethod.POST)
	@PostMapping("addAlien")
	public String addAlien(@ModelAttribute Alien a) {
		repo.save(a);
	
		return "result.jsp";
	}
}
