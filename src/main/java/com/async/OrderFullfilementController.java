package com.async;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.async.dto.Order;
import com.async.services.OrderFullfilmentService;

@RestController
@RequestMapping("/orders")
public class OrderFullfilementController {

	@Autowired
	private OrderFullfilmentService service;
	
	@PostMapping
	public ResponseEntity<Order> processOrder(@RequestBody Order order) throws InterruptedException {
		service.processOrder(order);//synchronous call
		
		//async call for all below
		service.notifyUser(order);
		service.assignToVendor(order);
		service.packaingProduct(order);
		service.assignToDeliveryPartner(order);
		service.assignToTrailerAndDispatch(order);
		return ResponseEntity.ok(order);
		
	}
	
}
