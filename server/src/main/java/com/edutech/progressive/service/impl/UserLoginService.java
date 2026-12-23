package com.edutech.progressive.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.edutech.progressive.dto.UserRegistrationDTO;
import com.edutech.progressive.entity.User;

public interface UserLoginService {

    void registerUser(UserRegistrationDTO userRegistrationDTO) throws Exception;

    User getUserByUsername(String username);

    User getUserDetails(int userId);

    UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException;
}