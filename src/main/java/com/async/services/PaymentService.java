package com.async.services;

import org.springframework.stereotype.Service;

import com.async.dto.Order;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentService {

	public void processPayment(Order order) throws InterruptedException {
		log.info("Initiate the payment Process : " + order.getProductId());

		// payment gateway
		Thread.sleep(2000L);

		log.info("Completed the Payment Process : " + order.getProductId());
	}
}
