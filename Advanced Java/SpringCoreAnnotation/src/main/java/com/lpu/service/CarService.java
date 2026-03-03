package com.lpu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.dao.CarDao;
import com.lpu.entity.Car;

@Service
public class CarService {

	@Autowired
	private CarDao dao;

	public void registerCar(Car car) {
		dao.save(car);
	}
}