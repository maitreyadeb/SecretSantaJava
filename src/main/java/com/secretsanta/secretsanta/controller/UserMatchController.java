package com.secretsanta.secretsanta.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.secretsanta.secretsanta.dto.UserMatchDto;
import com.secretsanta.secretsanta.service.UserMatchService;

@RestController
@RequestMapping("/api/user")
public class UserMatchController {

    @Autowired
    private UserMatchService userMatchService;

    @GetMapping("/match")  //Untested//Maitreya
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<UserMatchDto> getMyMatch() {
        // Assuming user ID can be retrieved from JWT token
        Long userId = 1L;
        UserMatchDto match = userMatchService.getMyMatch(userId);
        return ResponseEntity.ok(match);
    }
}
