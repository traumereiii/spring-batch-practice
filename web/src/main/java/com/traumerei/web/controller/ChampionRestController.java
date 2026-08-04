package com.traumerei.web.controller;

import com.traumerei.web.dto.ChampionResponse;
import com.traumerei.web.service.ChampionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class ChampionRestController {

    private final ChampionService championService;

    @GetMapping("/api/champions")
    public List<ChampionResponse> list(Pageable pageable) {
        return this.championService.list(pageable);
    }

}
