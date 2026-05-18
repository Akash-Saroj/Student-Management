package com.tys.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tys.entity.User;
import java.util.Optional;


public interface UserRepo extends JpaRepository<User, Integer> {
	Optional<User> findByEmail(String email);

}
