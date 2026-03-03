package com.lpu;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PersonDriver {
	public static void main(String[] args) {
		
	ApplicationContext context = new AnnotationConfigApplicationContext(Myconfig.class);
	Person p = context.getBean("person", Person.class);
	
	System.out.println(p.getId());
	System.out.println(p.getName());
	AadharCard card = p.getCard();
	card.getInfo();
	
	
	}
}
