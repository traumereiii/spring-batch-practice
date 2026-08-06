
package com.safed.support.springbatchpractice.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.Objects;

@Data
public final class Champion {
    private Long id;
    private String championKey;
    private String nameKo;
    private String nameEn;
    private String title;
    private ChampionRegion region;
    private ChampionRole role;
    private ResourceType resourceType;
    private LocalDate releaseDate;
}
