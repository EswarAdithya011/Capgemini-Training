package com.lpu;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?> [] getRootConfigClasses() {
		return null; // No need of this
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		return new Class[] {MyConfig.class}; // This is for dispatch Servlet 
		
	}

	@Override
	protected String[] getServletMappings() {
		
		return new String[] {"/"}; 			// Common for every project
	}
	
}
