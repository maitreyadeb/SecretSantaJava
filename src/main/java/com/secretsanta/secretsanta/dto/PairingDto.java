package com.secretsanta.secretsanta.dto;

// PairingDto.java
public class PairingDto {
    private String santaName;
    private String recipientName;
    private String teamName;

    public String getSantaName() {
        return santaName;
    }

    public void setSantaName(String santaName) {
        this.santaName = santaName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
}
