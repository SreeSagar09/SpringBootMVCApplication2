package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping(path = "/app")
public class AppController {
	
	@GetMapping(path = "/homePage")
	public ModelAndView getHomePage() {
		
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("home");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView = new ModelAndView("error");
		}
		return modelAndView;
	}
	
	@GetMapping(path = "/page1")
	public ModelAndView getPage1() {
		
		ModelAndView modelAndView = new ModelAndView();
		try {
			modelAndView.setViewName("page1");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.setViewName("error");
		}
		return modelAndView;
	}
	
	@GetMapping(path = "/page2")
	public ModelAndView getPage2() {
		
		ModelAndView modelAndView = new ModelAndView();
		try {
			modelAndView.setViewName("page2");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.setViewName("error");
		}
		return modelAndView;
	}
	
	@GetMapping(path = "/page3")
	public ModelAndView getPage3() {
		
		ModelAndView modelAndView = new ModelAndView();
		try {
			modelAndView.setViewName("page3");
		} catch (Exception e) {
			e.printStackTrace();
			modelAndView.setViewName("error");
		}
		return modelAndView;
	}
	
}
