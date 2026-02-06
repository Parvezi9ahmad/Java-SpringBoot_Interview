package com.examples.filterandinterceptor.filters;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@Component
public class TimimgIntercepter implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		long startTime = System.currentTimeMillis();
		System.out.println("INTERCEPTER-> [" + request.getMethod() + " " + request.getRequestURI() + " ]");
		request.setAttribute("startTime", startTime);
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {
		Long startTime = (Long) request.getAttribute("startTime");

		if (startTime != null) {
			long duration = System.currentTimeMillis() - startTime;
			System.out.println(
					"INTERCEPTER-> [" + request.getMethod() + " " + request.getRequestURI() + " ] took" + duration);
		}

	
	}

}
