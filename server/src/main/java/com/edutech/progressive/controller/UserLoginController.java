package com.edutech.progressive.controller;
 
import com.edutech.progressive.dto.LoginRequest;
import com.edutech.progressive.dto.LoginResponse;
import com.edutech.progressive.dto.UserRegistrationDTO;
import com.edutech.progressive.entity.User;
import com.edutech.progressive.jwt.JwtUtil;
import com.edutech.progressive.service.impl.UserLoginServiceImpl;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
 
@RestController
@RequestMapping("/auth")
public class UserLoginController {
 
    @Autowired
    private UserLoginServiceImpl userLoginServiceImpl;
 
    @Autowired
    private AuthenticationManager authenticationManager;
 
    @Autowired
    private JwtUtil jwtUtil;
 
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestBody UserRegistrationDTO registrationDTO) {
 
        if (!"PATIENT".equals(registrationDTO.getRole())
&& !"DOCTOR".equals(registrationDTO.getRole())) {
 
            return ResponseEntity.badRequest()
                    .body("Invalid role. Only 'PATIENT' or 'DOCTOR' allowed.");
        }
 
        try {
            userLoginServiceImpl.registerUser(registrationDTO);
 
            User user = userLoginServiceImpl
                    .getUserByUsername(registrationDTO.getUsername());
 
            return new ResponseEntity<>(user, HttpStatus.CREATED);
 
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
 
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @RequestBody LoginRequest loginRequest) {
 
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
 
            User user = userLoginServiceImpl
                    .getUserByUsername(loginRequest.getUsername());
 
            if (user == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }
 
            String token = jwtUtil.generateToken(
                    loginRequest.getUsername()
            );
 
            Integer patientId = user.getPatient() != null
                    ? user.getPatient().getPatientId()
                    : null;
 
            Integer doctorId = user.getDoctor() != null
                    ? user.getDoctor().getDoctorId()
                    : null;
 
            LoginResponse response = new LoginResponse(
                    token,
                    user.getRole(),
                    user.getUserId(),
                    patientId,
                    doctorId
            );
 
            return ResponseEntity.ok(response);
 
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
 
   @GetMapping("/user/{userId}")
public ResponseEntity<?> getUserDetails(
        @PathVariable int userId) {
 
    try {
        User user = userLoginServiceImpl.getUserDetails(userId);
 
        if (user == null) {
            return ResponseEntity.badRequest()
                    .body("User not found with ID: " + userId);
        }
 
        return ResponseEntity.ok(user);
 
    } catch (RuntimeException e) {
        return ResponseEntity.badRequest()
                .body(e.getMessage());
    }
}
}