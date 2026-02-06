package com.examples.filterandinterceptor.filters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class IntercepterConfig implements WebMvcConfigurer {

	@Autowired
	private RoleCheckIntercepter roleCheckIntercepter;
	
	@Autowired
	private TimimgIntercepter timingIntercepter;

	@Override
	public void addInterceptors(InterceptorRegistry registry) {

		registry.addInterceptor(roleCheckIntercepter).addPathPatterns("/app/**");
		registry.addInterceptor(timingIntercepter);
	}

}
