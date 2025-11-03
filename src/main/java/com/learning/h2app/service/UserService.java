package com.learning.h2app.service;

import org.springframework.stereotype.Service;

import com.learning.h2app.model.User;

@Service
public interface UserService {
	public User saveUser(User user);

}
