package com.secretsanta.secretsanta.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.secretsanta.secretsanta.dto.DesignationDto;
import com.secretsanta.secretsanta.dto.TeamDto;
import com.secretsanta.secretsanta.service.MasterDataService;

@RestController
@RequestMapping("/api/master")
public class MasterDataController {

    @Autowired
    private MasterDataService masterDataService;

    @GetMapping("/teams")
    public ResponseEntity<List<TeamDto>> getTeams() {
        List<TeamDto> teams = masterDataService.getAllTeams();
        return ResponseEntity.ok(teams);
    }

    @PostMapping("/teams")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> addTeam(@RequestBody String teamName) {
        masterDataService.addTeam(teamName);
        return ResponseEntity.ok("Team added successfully");
    }

    @PutMapping("/teams/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateTeam(@PathVariable Long id, @RequestBody String newName) {
        masterDataService.updateTeam(id, newName);
        return ResponseEntity.ok("Team updated successfully");
    }

    @DeleteMapping("/teams/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteTeam(@PathVariable Long id) {
        masterDataService.deleteTeam(id);
        return ResponseEntity.ok("Team deleted successfully");
    }

    @GetMapping("/designations")
    public ResponseEntity<List<DesignationDto>> getDesignations() {
        List<DesignationDto> designations = masterDataService.getAllDesignations();
        return ResponseEntity.ok(designations);
    }

    @PostMapping("/designations")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> addDesignation(@RequestBody String designationName) {
        masterDataService.addDesignation(designationName);
        return ResponseEntity.ok("Designation added successfully");
    }

    @PutMapping("/designations/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateDesignation(@PathVariable Long id, @RequestBody String newName) {
        masterDataService.updateDesignation(id, newName);
        return ResponseEntity.ok("Designation updated successfully");
    }

    @DeleteMapping("/designations/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteDesignation(@PathVariable Long id) {
        masterDataService.deleteDesignation(id);
        return ResponseEntity.ok("Designation deleted successfully");
    }
}
