package com.mgm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.mgm.entity.District;
import com.mgm.entity.State;
import com.mgm.service.service;

@Controller
public class controller {
	@Autowired
	private service service;
	
//	public String showDropdown(Model model) {
//        List<State> states = service.printstate();
//        List<District> districts = service.printdistrict();
//        
//
//        System.out.println("States: " + states);
//        System.out.println("Districts: " + districts);
//
//        model.addAttribute("states", states);
//        model.addAttribute("districts", districts);
//
//        return "dropdown"; // This should be dropdown.jsp
//    }
	
	@GetMapping("/submitForm") // or @RequestMapping("/alldata")
	public ModelAndView alldata() {
	    List<State> printstate = service.printstate();
	    List<District> printdistrict = service.printdistrict();
	    System.out.println("States: " + printstate); // Confirm data is printed
	    ModelAndView mv = new ModelAndView();
	    mv.setViewName("index"); // NOT index.jsp if you use ViewResolver
	    mv.addObject("states", printstate);
	    mv.addObject("districts", printdistrict);// Rename to "states" for clarity
	    return mv;
	}

	

}
