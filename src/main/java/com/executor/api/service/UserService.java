package com.executor.api.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.executor.api.entity.User;
import com.executor.api.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService {

	@Autowired
	private UserRepository repository;

	@Async("taskExecutor")
	public CompletableFuture<List<User>> saveUser(MultipartFile file) throws Exception {
		long start = System.currentTimeMillis();
		List<User> users = parseCSVFile(file);
		log.info("users saving in db {}", users.size() + "" + Thread.currentThread().getName());
		users = repository.saveAll(users);
		long end = System.currentTimeMillis();
		log.info("TOtoal time {}", (end - start));
		return CompletableFuture.completedFuture(users);

	}
	
	

	@Async("taskExecutor")
	public CompletableFuture<List<User>> findAllUsers() {
		log.info("get list of user by " + Thread.currentThread().getName());
		List<User> users = repository.findAll();
		return CompletableFuture.completedFuture(users);
	}

	private List<User> parseCSVFile(final MultipartFile file) throws Exception {
		final List<User> users = new ArrayList<>();
		try {
			try (final BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
				String line;
				while ((line = br.readLine()) != null) {
					final String[] data = line.split(",");
					final User user = new User();
					user.setName(data[0]);
					user.setEmail(data[1]);
					user.setGender(data[2]);
					users.add(user);
				}
				return users;
			}
		} catch (final IOException e) {
			log.error("Failed to parse CSV file {}", e);
			throw new Exception("Failed to parse CSV file {}", e);
		}
	}
}
