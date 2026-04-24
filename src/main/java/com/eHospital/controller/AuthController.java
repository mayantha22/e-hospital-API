package com.eHospital.controller;

import com.eHospital.config.JwtUtil;
import com.eHospital.dto.LoginReqDto;
import com.eHospital.dto.RegisterReqDto;
import com.eHospital.entitie.User;
import com.eHospital.exception.InvalidRequestException;
import com.eHospital.repository.UserRepo;
import com.eHospital.services.Implementation.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, UserRepo userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userService = userService;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }


    //known issue
    // TODO: when registering as DOCTOR/PATIENT,
    // automatically create linked Doctor/Patient record
    @PostMapping("/register")
    public User userRegister(@RequestBody RegisterReqDto registerReqDto){

        User user = new User();

        user.setUsername(registerReqDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerReqDto.getPassword()));
        user.setEmail(registerReqDto.getEmail());
        user.setRole(registerReqDto.getRole());

        return userRepo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginReqDto loginReqDto){

        UserDetails userDetails = userService.loadUserByUsername(loginReqDto.getUsername());

        if(passwordEncoder.matches(loginReqDto.getPassword() ,  userDetails.getPassword() )){
             return jwtUtil.genarateToken(loginReqDto.getUsername());
        }else{
            throw new InvalidRequestException("password and username arent match");
        }






    }
}
