package org.diploma.service;

import org.diploma.api.dto.LeaderChangeEventInformationRequestDto;

/**
 * Сервис обработки информации о состоянии кластера Patroni.
 */
public interface PatroniStateService {

    /**
     * Обработать событие изменение лидера кластера Patroni.
     */
    void handleLeaderChangeEvent(LeaderChangeEventInformationRequestDto requestDto);
}
