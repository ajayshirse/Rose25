package com.skillio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Employee {
	
	@GetMapping("/emp")
	public void empData() {
		 System.out.println("Hello Employee");	
	 }
	
	
	@GetMapping("/name")
	public void empName() {
		System.out.println("EMP NAME IS:- VINOD");
	}

}
