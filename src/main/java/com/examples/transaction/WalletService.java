package com.examples.transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WalletService {
	@Autowired
	private UserServiceTransaction service;

	@Transactional
	public void Transfer(Long senderId, Long RecieverId, Double amount) {
		service.debit(senderId, amount);
		service.credit(RecieverId, amount);
	}

}
