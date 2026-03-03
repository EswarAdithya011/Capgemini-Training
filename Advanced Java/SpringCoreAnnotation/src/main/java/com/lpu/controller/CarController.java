package com.lpu.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lpu.config.AppConfig;
import com.lpu.entity.Car;
import com.lpu.entity.Engine;
import com.lpu.service.CarService;

public class CarController {

	public static void main(String[] args) {

		ApplicationContext context =
				new AnnotationConfigApplicationContext(AppConfig.class);

		CarService service = context.getBean(CarService.class);

		Car car = context.getBean(Car.class);
		Engine engine = context.getBean(Engine.class);

		engine.setType("Petrol");
		engine.setHorsepower(150);

		car.setName("BMW");
		car.setEngine(engine);

		service.registerCar(car);
	}
}