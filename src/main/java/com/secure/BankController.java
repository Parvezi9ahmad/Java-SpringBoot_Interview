package com.secure;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfer")
public class BankController {

	@PostMapping("/debit")
	public String withDraw() {
		return "AMount deducted";
	}
}
