package com.ingaru.springbootmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ingaru.springbootmvc.model.Alien;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@RequestMapping("/")
	public String home() {
		System.out.println("Home page requested");
		return "index.jsp";
	}
	
//	@RequestMapping("add")
//	public String add(HttpServletRequest req) {
//		int i = Integer.parseInt(req.getParameter("num1"));
//		int j = Integer.parseInt(req.getParameter("num2"));
//		
//		int num3 = i + j;
//		HttpSession session = req.getSession();
//		session.setAttribute("num3", num3);
//				
//		//return "result.jsp?num3="+ num3;
//		return "result.jsp";
//		
//	}
	
//	@RequestMapping("add")
//	public String add(@RequestParam("num1") int i, @RequestParam("num2") int j, HttpSession session ) {
//
//		int num3 = i + j;
//		session.setAttribute("num3", num3);
//				
//		//return "result.jsp?num3="+ num3;
//		return "result.jsp";
//		
//	}
	
//	@RequestMapping("add")
//	public ModelAndView add(@RequestParam("num1") int i, @RequestParam("num2") int j ) {
//
//		ModelAndView mv = new ModelAndView();
//		mv.setViewName("result.jsp");
//		int num3 = i + j;
//		mv.addObject("num3", num3);
//				
//		return mv;
//		
//	}
//	
//	@RequestMapping("add")
//	public ModelAndView add(@RequestParam("num1") int i, @RequestParam("num2") int j ) {
//
//		ModelAndView mv = new ModelAndView("result.jsp");
//		//mv.setViewName("result.jsp");
//		int num3 = i + j;
//		mv.addObject("num3", num3);
////		session.setAttribute("num3", num3);
//		return mv;
//	}
	
//	@RequestMapping("add")
//	public String add(@RequestParam("num1") int i, @RequestParam("num2") int j, Model m ) {
//
//		int num3 = i + j;
//		m.addAttribute("num3", num3);
//		return "result.jsp";
//	}
	
	@RequestMapping("add")
	public String add(@RequestParam("num1") int i, @RequestParam("num2") int j, ModelMap m ) {

		int num3 = i + j;
		m.addAttribute("num3", num3);
		return "result.jsp";
	}
	
	@RequestMapping("addAlien")
	public String addAlien(@RequestParam("aid") int aid, @RequestParam("aname") String aname, Model m) {
		Alien a = new Alien();
		a.setAid(aid);
		a.setAname(aname);
		
		m.addAttribute("alien",a);
		
		return "result.jsp";
	}
}
