package org.diploma.api.dto;

import java.time.OffsetDateTime;


public record LeaderChangeEventInformationRequestDto(
        String eventType,
        String newLeaderName,
        OffsetDateTime timestamp,
        String cluster,
        String source
) {
}
