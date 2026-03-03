package com.lpu.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/lpu")
@RestController
public class LpuController {

		@RequestMapping("/m1")
		public String m1() {
			return "m1 method";
		}
		@PostMapping("/student")
		public String saveStudent() {
			// TODO Auto-generated method stub
			return "save student";
		}
		@PostMapping("/trainer")
		public String saveTrainer() {
			// TODO Auto-generated method stub
			return "save trainer";
		}
		@PostMapping("/security")
		public String saveSecurity() {
			// TODO Auto-generated method stub
			return "save security";
		}

	
}