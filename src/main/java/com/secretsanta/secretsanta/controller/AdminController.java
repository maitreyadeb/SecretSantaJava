package com.secretsanta.secretsanta.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.secretsanta.secretsanta.dto.PairingDto;
import com.secretsanta.secretsanta.service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/pair")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> initiatePairing() {
        adminService.initiatePairing();
        return ResponseEntity.ok("Pairing initiated and completed successfully");
    }

    @GetMapping("/pairings") //Untested//Maitreya //Admin should gift also
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<PairingDto>> getAllPairings() {
        List<PairingDto> pairings = adminService.getAllPairings();
        return ResponseEntity.ok(pairings);
    }
}
