package com.examples.transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WalletController {

	@Autowired
	private WalletService service;

	@PostMapping("/transfer")
	public String Transfer(@RequestParam(required=false) Long senderId , @RequestParam(required=false) Long RecieverId, @RequestParam(required=false) Double amount) {
		try {
			service.Transfer(senderId, RecieverId, amount);
		} catch (Exception e) {
			return "Transaction Failed :" + e.getMessage();
		}
		return "Tarnsaction Successfully Completed";
	}
}
