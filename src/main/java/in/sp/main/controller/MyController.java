package in.sp.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MyController {

//	@RequestMapping("/")
	@GetMapping("/")
	public String openHomePage() 
	{
		return "home-Page";
	}
	
	
	@GetMapping("/homePage")
	public String openHomePagee() 
	{
		return "home-Page";
	}
	
	@GetMapping("/aboutUsPage")
	public String openAboutUsPagee() 
	{
		return "about-us-Page";
	}
	
	@GetMapping("/contactUs")
	public String openContactUsPage() 
	{
		return "contact-us-page";
	}
	
	@GetMapping("/loginPage")
	public String openLoginPage() 
	{
		return "login-Page";
	}
	
	@GetMapping("/registerPage")
	public String openRegisterPage() 
	{
		return "register-Page";
	}
}
