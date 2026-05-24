package org.diploma.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.diploma.api.PatroniStateApi;
import org.diploma.api.dto.LeaderChangeEventInformationRequestDto;
import org.diploma.service.PatroniStateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
public class PatroniStateController implements PatroniStateApi {

    private final PatroniStateService patroniStateService;

    @Override
    public ResponseEntity<String> handleLeaderChangeEvent(
            @RequestBody LeaderChangeEventInformationRequestDto requestDto) {
        log.info("PatroniStateController: Происходит смена кластера патрони. Данные запроса: {}", requestDto.toString());
        if (!requestDto.eventType().equals("leader_initial") && !requestDto.eventType().equals("leader_changed"))
            throw new RuntimeException("Неверный тип события: " + requestDto.eventType());
        patroniStateService.handleLeaderChangeEvent(requestDto);
        return ResponseEntity.ok("Ok");
    }
}
