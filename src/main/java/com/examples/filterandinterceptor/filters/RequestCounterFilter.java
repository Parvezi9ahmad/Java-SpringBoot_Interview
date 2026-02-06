package com.examples.filterandinterceptor.filters;

import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
@Component
public class RequestCounterFilter implements Filter {

	private int count = 0;

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		System.out.println("FILTER->RequestCounterFilter->PreProcessingLogic");
		count++;
		request.setAttribute("requestNumber", count);

		chain.doFilter(request, response);

		response.getWriter().write("Request " + count + " Processed");
		System.out.println("FILTER->RequestCounterFilter->PostProcessingLogic");
	}

}
