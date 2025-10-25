package com.secretsanta.secretsanta.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.secretsanta.secretsanta.dto.LoginDto;
import com.secretsanta.secretsanta.dto.UserRegistrationDto;
import com.secretsanta.secretsanta.model.Designation;
import com.secretsanta.secretsanta.model.Team;
import com.secretsanta.secretsanta.model.User;
import com.secretsanta.secretsanta.repository.DesignationRepository;
import com.secretsanta.secretsanta.repository.TeamRepository;
import com.secretsanta.secretsanta.repository.UserRepository;
import com.secretsanta.security.JwtUtils;

@Service
@Transactional
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private DesignationRepository designationRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtUtils jwtUtils;

    public void registerUser(UserRegistrationDto registrationDto) {
        if (userRepository.findByEmail(registrationDto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }
        User newUser = new User();
        newUser.setFullName(registrationDto.getFullName());
        newUser.setEmail(registrationDto.getEmail());
        newUser.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        Team team = teamRepository.findById(registrationDto.getTeamId()).orElseThrow(() -> new RuntimeException("Team not found"));
        newUser.setTeam(team);
        Designation designation = designationRepository.findById(registrationDto.getDesignationId()).orElseThrow(() -> new RuntimeException("Designation not found"));
        newUser.setDesignation(designation); 
        
        //Uncomment after adding designation to registration DTO
        newUser.setRole("USER");
        userRepository.save(newUser);
    }

    public void registerAdmin(UserRegistrationDto registrationDto) {
        if (userRepository.findByEmail(registrationDto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }
        User newUser = new User();
        newUser.setFullName(registrationDto.getFullName());
        newUser.setEmail(registrationDto.getEmail());
        newUser.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        Team team = teamRepository.findById(registrationDto.getTeamId()).orElseThrow(() -> new RuntimeException("Team not found"));
        newUser.setTeam(team);
        Designation designation = designationRepository.findById(registrationDto.getDesignationId()).orElseThrow(() -> new RuntimeException("Designation not found"));
        newUser.setDesignation(designation); 
        
        //Uncomment after adding designation to registration DTO
        newUser.setRole("ADMIN");
        userRepository.save(newUser);
    }

    public String authenticateUser(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));
        
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtUtils.generateJwtToken(authentication);
    }
}
