package com.examples.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositoryTranasaction extends JpaRepository<Users, Long> {

}
