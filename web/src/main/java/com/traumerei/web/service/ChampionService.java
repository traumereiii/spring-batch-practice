package com.traumerei.web.service;

import com.traumerei.web.domain.ChampionRepository;
import com.traumerei.web.dto.ChampionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ChampionService {

    private final ChampionRepository championRepository;


    public List<ChampionResponse> list(Pageable pageable) {
        return championRepository.findAll(pageable)
                .stream()
                .map(ChampionResponse::new)
                .toList();
    }

}
