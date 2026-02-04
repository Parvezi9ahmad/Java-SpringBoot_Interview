package com.examples.transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceTransaction {

	@Autowired
	private UserRepositoryTranasaction userRepo;

	@Transactional(propagation=Propagation.SUPPORTS)
	public void debit(Long id, Double amount) {
		Users user = userRepo.findById(id).orElseThrow();
		user.setBalance(user.getBalance() - amount);
		userRepo.save(user);
		
		user.setBalance(user.getBalance() - amount);
		userRepo.save(user);
	}

	@Transactional(propagation=Propagation.NOT_SUPPORTED)
	public void credit(Long id, Double amount) {
		Users user = userRepo.findById(id).orElseThrow();
		user.setBalance(user.getBalance() + amount);
		userRepo.save(user);
		
		int a=1/0;
		
		user.setBalance(user.getBalance() + amount);
		userRepo.save(user);
	}
}
