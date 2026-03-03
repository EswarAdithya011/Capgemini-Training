package com.lpu;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@SuppressWarnings("unused")
@Controller // Indicates this class is the controller // Takes request and send response to Client(Browser)
public class MyController {
	
	@RequestMapping("/vs")
	public String homePage() {
		return "home";
	}
	
	@RequestMapping("/hi")
	public String takeReqHi() {
		return "page";
	}
	@RequestMapping("/about")
	public String aboutPage() {
		return "about";
	}
	@RequestMapping("login")
	public String loginPage(Model model) {
		return "login";
	}
	@RequestMapping("/data") 
	public String sendData (Model model) {
		model.addAttribute("name", "Raju");
		model.addAttribute("phone", "888");
		loginPage(model);
		
		return "display";
	}
	@RequestMapping("/mv")
	public ModelAndView sendData2 (ModelAndView mv) {
		mv.addObject("name", "Eswar"); 	// Setting data for jsp page
		mv.addObject("phone", "8297");	// setting data in MV
		mv.setViewName("display.jsp");
		return mv;
	}
//	@RequestMapping("/reg")
//	public ModelAndView register(@RequestParam(value = "n") String name, 
//								 @RequestParam(value = "p") String phone, 
//								 @RequestParam(value = "e") String email) {
////		System.out.println(name);
////		System.out.println(phone);
////		System.out.println(email);	
//		
//		ModelAndView mv = new ModelAndView();
//		mv.addObject("name", name);
//		mv.addObject("phone", phone);
//		mv.addObject("email", email);
//		mv.setViewName("display.jsp");
//		return mv;
//	}
	
	@RequestMapping("/reg")
	public ModelAndView register2(@ModelAttribute Student s) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("name", s.getName());
		mv.addObject("phone", s.getPhone());
		mv.addObject("email", s.getEmail());
		mv.setViewName("display");
		return mv;
	}
}
