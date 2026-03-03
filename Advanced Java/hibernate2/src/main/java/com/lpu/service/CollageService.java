package com.lpu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.dao.CollageDao;
import com.lpu.entity.Collage;

@Component
public class CollageService {
	@Autowired
	private CollageDao dao;
	
	public void registerCollage (Collage collage) {
		dao.saveCollage(collage);
		
	}
}
