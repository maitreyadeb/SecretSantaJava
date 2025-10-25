package com.secretsanta.secretsanta.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.secretsanta.secretsanta.dto.UserMatchDto;
import com.secretsanta.secretsanta.model.Pairing;
import com.secretsanta.secretsanta.repository.PairingRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserMatchService {

    @Autowired
    private PairingRepository pairingRepository;

    public UserMatchDto getMyMatch(Long userId) {
        Optional<Pairing> pairing = pairingRepository.findBySantaUserId(userId);
        if (pairing.isPresent()) {
            UserMatchDto dto = new UserMatchDto();
            dto.setRecipientName(pairing.get().getRecipientUser().getFullName());
            return dto;
        }
        return null; // Or throw an exception if no match is found
    }
}
