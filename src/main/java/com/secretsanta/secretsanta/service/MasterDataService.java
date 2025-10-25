package com.secretsanta.secretsanta.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.secretsanta.secretsanta.dto.DesignationDto;
import com.secretsanta.secretsanta.dto.TeamDto;
import com.secretsanta.secretsanta.model.Designation;
import com.secretsanta.secretsanta.model.Team;
import com.secretsanta.secretsanta.repository.DesignationRepository;
import com.secretsanta.secretsanta.repository.TeamRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class MasterDataService {

    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private DesignationRepository designationRepository;

    public List<TeamDto> getAllTeams() {
        return teamRepository.findAll().stream()
                .map(team -> {
                    TeamDto dto = new TeamDto();
                    dto.setId(team.getId());
                    dto.setName(team.getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public void addTeam(String name) {
        Team team = new Team();
        team.setName(name);
        teamRepository.save(team);
    }
    public void updateTeam(Long id, String newName) {
        Team team = teamRepository.findById(id).orElseThrow();
        team.setName(newName);
        teamRepository.save(team);
    }

    public void deleteTeam(Long id) {
        teamRepository.deleteById(id);
    }

    public List<DesignationDto> getAllDesignations() {
        return designationRepository.findAll().stream()
                .map(designation -> {
                    DesignationDto dto = new DesignationDto();
                    dto.setId(designation.getId());
                    dto.setName(designation.getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public void addDesignation(String name) {
        Designation designation = new Designation();
        designation.setName(name);
        designationRepository.save(designation);
    }

    public void updateDesignation(Long id, String newName) {
        Designation designation = designationRepository.findById(id).orElseThrow();
        designation.setName(newName);
        designationRepository.save(designation);
    }

    public void deleteDesignation(Long id) {
        designationRepository.deleteById(id);
    }
}

