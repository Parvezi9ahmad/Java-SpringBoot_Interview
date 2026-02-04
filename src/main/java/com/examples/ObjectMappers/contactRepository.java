package com.examples.ObjectMappers;

import org.springframework.data.jpa.repository.JpaRepository;

public interface contactRepository extends JpaRepository<Contact, Long> {

}
