package com.kodnest.api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kodnest.api.service.RequestService;

@Controller
@RequestMapping("/api")
public class RequestController {

	RequestService ref;

	public RequestController(RequestService ref) {
		super();
		this.ref = ref;
	}
	@GetMapping("/")
	String home() {
		return "home";
	}
	
	@GetMapping("/calculate")
	String calculate(@RequestParam("num1") double x,@RequestParam("num2") double y,@RequestParam String operation, Model m) {
		double result = 0;
		switch(operation) {
		case "add":
			result = ref.add(x,y);
			break;
		case "sub":
			result = ref.sub(x,y);
			break;
		case "mul":
			result = ref.mul(x,y);
			break;
		case "div":
			result = ref.div(x,y);
			break;
		default :
//			m.addAttribute("error", "Invalid Operation");
			return "result";
		}
		m.addAttribute("num1", x);
		m.addAttribute("num2", y);
		m.addAttribute("operation", operation);
		m.addAttribute("result", result);
		return "result";
	}
}

