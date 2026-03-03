package com.lpu;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // Indicates this class is the controller // Takes request and send response to Client(Browser)
public class MyController {
	
	@RequestMapping("/hi")
	public String takeReqHi() {
		return "page.jsp";
	}
	@RequestMapping("/about")
	public String aboutPage() {
		return "about.jsp";
	}
	@RequestMapping("login")
	public String loginPage() {
		return "login.jsp";
	}
}
