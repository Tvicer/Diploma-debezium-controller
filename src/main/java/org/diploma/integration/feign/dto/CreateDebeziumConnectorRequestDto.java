package org.diploma.integration.feign.dto;

public record CreateDebeziumConnectorRequestDto(

        String name,
        CreateDebeziumConnectorConfigRequestDto config
) {
}
