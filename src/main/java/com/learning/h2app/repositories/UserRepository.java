package com.learning.h2app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.h2app.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
