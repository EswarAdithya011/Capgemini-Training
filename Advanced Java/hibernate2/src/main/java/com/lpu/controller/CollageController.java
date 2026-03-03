package com.lpu.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lpu.config.Myconfig;
import com.lpu.entity.Collage;
import com.lpu.service.CollageService;

public class CollageController {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(Myconfig.class);
		CollageService service = ac.getBean(CollageService.class);
		
		service.registerCollage(new Collage(111, "lpu"));
	}
}
