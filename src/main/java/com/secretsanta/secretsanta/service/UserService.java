package com.secretsanta.secretsanta.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.secretsanta.secretsanta.dto.UserDto;
import com.secretsanta.secretsanta.model.Team;
import com.secretsanta.secretsanta.model.User;
import com.secretsanta.secretsanta.repository.TeamRepository;
import com.secretsanta.secretsanta.repository.UserRepository;

import jakarta.transaction.Transactional;

import com.secretsanta.secretsanta.model.Designation;
import com.secretsanta.secretsanta.repository.DesignationRepository;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private DesignationRepository designationRepository;

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    //Not Required -Registration API to be used
    public UserDto createUser(UserDto userDto) {
        User user = new User();
        // Set properties from userDto
        // You'll need to fetch Team and Designation entities based on names or IDs
        // For simplicity, we'll assume DTO contains IDs and we will fetch the entities
        long teamId = Long.valueOf(userDto.getTeamId());
        Team team = teamRepository.findById(teamId).orElseThrow();
        user.setTeam(team);
        // Fetch and set Designation
        Designation designation = designationRepository.findById(Long.valueOf(userDto.getDesignationId())).orElseThrow();
        user.setDesignation(designation);
        // Set other properties
        user.setFullName(userDto.getFullName());
        user.setEmail(userDto.getEmail());
        user.setRole(userDto.getRole());
        // Then save the user
        userRepository.save(user);

        return convertToDto(user);
    }

    public UserDto updateUser(Long id, UserDto userDto) {
        User user = userRepository.findById(id).orElseThrow();
        user.setFullName(userDto.getFullName());
        user.setEmail(userDto.getEmail());
        user.setRole(userDto.getRole());
        userRepository.save(user);
        return convertToDto(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setTeamId(String.valueOf(user.getTeam().getId()));
        dto.setTeamName(user.getTeam().getName());
        dto.setDesignationId(String.valueOf(user.getDesignation().getId()));
        dto.setDesignationName(user.getDesignation().getName());
        dto.setRole(user.getRole());
        return dto;
    }
}
