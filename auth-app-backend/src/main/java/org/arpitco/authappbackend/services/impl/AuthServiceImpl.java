package org.arpitco.authappbackend.services.impl;

import lombok.AllArgsConstructor;
import org.arpitco.authappbackend.dtos.UserDto;
import org.arpitco.authappbackend.services.AuthService;
import org.arpitco.authappbackend.services.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private  final PasswordEncoder passwordEncoder;


    @Override
    public UserDto registerUser(UserDto userDto) {
        //logic
        //verify email
        //verify password
        //default roles
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));

        return userService.createUser(userDto);
    }
}
