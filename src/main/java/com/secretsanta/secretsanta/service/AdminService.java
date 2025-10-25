package com.secretsanta.secretsanta.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.secretsanta.secretsanta.dto.PairingDto;
import com.secretsanta.secretsanta.model.Pairing;
import com.secretsanta.secretsanta.model.Team;
import com.secretsanta.secretsanta.model.User;
import com.secretsanta.secretsanta.repository.PairingRepository;
import com.secretsanta.secretsanta.repository.TeamRepository;
import com.secretsanta.secretsanta.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AdminService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private PairingRepository pairingRepository;

    public void initiatePairing() {
        // Clear previous pairings
        pairingRepository.deleteAll();

        List<User> allUsers = userRepository.findAll();
        User adminUser = userRepository.findByRole("ADMIN").orElse(null);

        // Separate users to pair from the admin and the orphan user if one exists
        List<User> usersToPair = allUsers.stream()
                .filter(u -> !u.getRole().equals("ADMIN"))
                .collect(Collectors.toList());

        User orphanUser = null;
        if (usersToPair.size() % 2 != 0) {
            // Pick a random user to be the orphan
            Collections.shuffle(usersToPair);
            orphanUser = usersToPair.remove(0);
        }

        List<Pairing> pairings = new ArrayList<>();
        
        // Group users by team
        Map<Team, List<User>> usersByTeam = usersToPair.stream()
                .collect(Collectors.groupingBy(User::getTeam));

        // Pair users within each team
        for (Map.Entry<Team, List<User>> entry : usersByTeam.entrySet()) {
            List<User> teamMembers = entry.getValue();
            Team team = entry.getKey();
            Collections.shuffle(teamMembers);

            int i = 0;
            while (i < teamMembers.size() - 1) {
                User santa = teamMembers.get(i);
                User recipient = teamMembers.get(i + 1);
                pairings.add(createPairing(santa, recipient, team));
                pairings.add(createPairing(recipient, santa, team));
                i += 2;
            }
        }
        
        // Handle the final unpaired user with the admin
        if (orphanUser != null && adminUser != null) {
            pairings.add(createPairing(orphanUser, adminUser, orphanUser.getTeam()));
        }
        
        pairingRepository.saveAll(pairings);
    }

    public List<PairingDto> getAllPairings() {
        return pairingRepository.findAll().stream()
                .map(pairing -> {
                    PairingDto dto = new PairingDto();
                    dto.setSantaName(pairing.getSantaUser().getFullName());
                    dto.setRecipientName(pairing.getRecipientUser().getFullName());
                    dto.setTeamName(pairing.getTeam().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    private Pairing createPairing(User santa, User recipient, Team team) {
        Pairing pairing = new Pairing();
        pairing.setSantaUser(santa);
        pairing.setRecipientUser(recipient);
        pairing.setTeam(team);
        return pairing;
    }
}





