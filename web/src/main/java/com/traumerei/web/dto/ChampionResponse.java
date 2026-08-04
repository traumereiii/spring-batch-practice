package com.traumerei.web.dto;

import com.traumerei.web.domain.Champion;
import com.traumerei.web.domain.ChampionRegion;
import com.traumerei.web.domain.ChampionRole;
import com.traumerei.web.domain.ResourceType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

public record ChampionResponse(
        Long id,
        String championKey,
        String nameKo,
        String nameEn,
        String title,
        ChampionRegion region,
        ChampionRole role,
        ResourceType resourceType,
        LocalDate releaseDate
) {
    public ChampionResponse(Champion entity) {
        this(entity.getId(), entity.getChampionKey(), entity.getNameKo(), entity.getNameEn(), entity.getTitle(), entity.getRegion(), entity.getRole(), entity.getResourceType(), entity.getReleaseDate());
    }
}
