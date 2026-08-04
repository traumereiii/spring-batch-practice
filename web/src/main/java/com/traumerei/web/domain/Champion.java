package com.traumerei.web.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Table(name = "champions")
@Entity
public class Champion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "champion_id")
    private Long id;

    private String championKey;     // Aatrox
    private String nameKo;          // 아트록스
    private String nameEn;          // Aatrox
    private String title;           // 다르킨의 검

    @Enumerated(EnumType.STRING)
    private ChampionRegion region;

    @Enumerated(EnumType.STRING)
    private ChampionRole role;

    @Enumerated(EnumType.STRING)
    private ResourceType resourceType; // MANA

    private LocalDate releaseDate;

    public Champion() {}

    public Champion(String championKey, String nameKo, String nameEn, String title, ChampionRegion region, ChampionRole role, ResourceType resourceType, LocalDate releaseDate) {
        this.championKey = championKey;
        this.nameKo = nameKo;
        this.nameEn = nameEn;
        this.title = title;
        this.region = region;
        this.role = role;
        this.resourceType = resourceType;
        this.releaseDate = releaseDate;
    }

}
