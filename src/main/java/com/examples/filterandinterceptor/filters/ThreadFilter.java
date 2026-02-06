package com.examples.filterandinterceptor.filters;

import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

@Component
public class ThreadFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		System.out.println("FILTER->ThreadFilter->PreProcessing");
		long id = Thread.currentThread().getId();
		request.setAttribute("threadId", id);

		chain.doFilter(request, response);

		System.out.println("FILTER->ThreadFilter->PostProcessing");

	}

}
