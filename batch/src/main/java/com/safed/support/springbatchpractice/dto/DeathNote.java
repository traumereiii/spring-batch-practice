package com.safed.support.springbatchpractice.dto;

public record DeathNote(
        String victimId,
        String victimName,
        String executionDate,
        String causeOfDeath
) {
}
