package com.examples.ExceptionHandling;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes= {TestController.class})
public class ExceptionHandlerController {

		
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String,String> getArithmaticException(ArithmeticException e) {
		Map<String,String> mapValue=new HashMap<>();
		mapValue.put("error", e.getClass() + " : " + e.getMessage());
		return mapValue;
	}

	@ExceptionHandler(NullPointerException.class)
	@ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
	public String getNullPointerException(NullPointerException e) {
		return e.getClass() + " : " + e.getMessage();
	}
	
	@ExceptionHandler(TestException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String getTestException(TestException e) {
		return e.getClass()+" : "+e.getMessage();
	}
}
