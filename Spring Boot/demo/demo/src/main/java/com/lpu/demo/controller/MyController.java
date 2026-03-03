package com.lpu.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.demo.entity.Student;

import ch.qos.logback.core.net.SyslogOutputStream;

@RestController
public class MyController { // This is a simple API
	@GetMapping("/hi")
	public String takeReq() {
		return "byeeeeeeeeeeee";
	}
	
	@GetMapping("/takeData")
	public String takeData(@RequestParam int id, @RequestParam String name) {
		return "ID = " + id + " NAME = " + name;
	}
	@GetMapping("/takeData2/{studentId}")
	public String takeData2(@PathVariable int id) {
		return "ID: " + id;
	}
	@GetMapping("/takeData3/{id}/{name}")
	public String takeData3(@PathVariable int id, @PathVariable String name) {
		return "ID: " + id + " name: " + name;
	}
	//URL -> http://localhost:8080/takeData4/55/college/88
	@GetMapping("/takeData4/{sId}/college/{cId}")
	public String takeData4(@PathVariable int sId, @PathVariable int cId) {
		return "sId = " + sId + " cId = " + cId;
		}
	//URL -> http://localhost:8080/takeData4/55/college/88
		@GetMapping("/takeData5/{sId}")
		public String takeData5(@PathVariable int sId, @RequestParam String name) {
			return "sId = " + sId + " name = " + name;
			}
		@GetMapping("/takeData6")
		public String takeData6(@RequestHeader int id, @RequestHeader String name) {
			return "ID = " + id + " NAME = " + name;
		}
		@GetMapping("/student3")
		public String getStudent(@RequestBody Student s) {
			System.out.println(s.getId());
			System.out.println(s.getName());
			System.out.println(s.getPhone());
			
			return s.getName() + " is received";
		}
		@GetMapping("/student2")
		public Student getStudent2(@RequestBody Student s) {
			return s;
		}
}
