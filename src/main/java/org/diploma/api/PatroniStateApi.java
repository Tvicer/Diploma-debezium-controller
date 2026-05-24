package org.diploma.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.diploma.api.dto.LeaderChangeEventInformationRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * API для получения информации о состоянии кластера Patroni.
 */
@Tag(name = "API для получения информации о состоянии кластера Patroni.")
@RequestMapping("/api/v1/patroni/state")
public interface PatroniStateApi {

    /**
     * Получить информацию о состоянии кластера Patroni.
     */
    @Operation(
            summary = "Получить информацию о состоянии кластера Patroni."
    )
    @PostMapping("/leader/change")
    ResponseEntity<String> handleLeaderChangeEvent(
            @RequestBody LeaderChangeEventInformationRequestDto requestDto);
}
