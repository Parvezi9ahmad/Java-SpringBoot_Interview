package com.async.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.async.dto.Order;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderFullfilmentService {

	@Autowired
	private InventryService inventryService;

	@Autowired
	private PaymentService paymentService;

	public Order processOrder(Order order) throws InterruptedException {
		order.setTrackingId(UUID.randomUUID().toString());
		if (inventryService.checkProductAvailability(order.getProductId())) {
			paymentService.processPayment(order);
		} else {
			throw new RuntimeException("Technical issue please retyr");
		}
		return order;
	}

	@Async("asyncCall")
	public void notifyUser(Order order) throws InterruptedException {
		Thread.sleep(4000L);
		log.info("Notified to user user :" + Thread.currentThread().getName());
	}

	@Async("asyncCall")
	public void assignToVendor(Order order) throws InterruptedException {
		Thread.sleep(5000L);
		log.info("Assigned to Vender :" + Thread.currentThread().getName());
	}

	@Async("asyncCall")
	public void packaingProduct(Order order) throws InterruptedException {
		Thread.sleep(2000L);
		log.info("Packaging completed :" + Thread.currentThread().getName());
	}

	@Async("asyncCall")
	public void assignToDeliveryPartner(Order order) throws InterruptedException {
		Thread.sleep(10000L);
		log.info("Delivery Partner Assign : " + Thread.currentThread().getName());
	}

	@Async("asyncCall")
	public void assignToTrailerAndDispatch(Order order) throws InterruptedException {
		Thread.sleep(3000L);
		log.info("Trailer Assign and order Dispatch " + Thread.currentThread().getName());
	}
}
