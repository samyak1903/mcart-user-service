package com.nagp.microservices.userservice.repository;

import com.nagp.microservices.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
	// Spring Data JPA automatically writes the SQL for standard operations!
}
