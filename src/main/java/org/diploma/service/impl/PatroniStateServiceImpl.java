package org.diploma.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.diploma.api.dto.LeaderChangeEventInformationRequestDto;
import org.diploma.integration.feign.dto.CreateDebeziumConnectorConfigRequestDto;
import org.diploma.integration.feign.dto.CreateDebeziumConnectorRequestDto;
import org.diploma.properties.PatroniNodeDto;
import org.diploma.properties.PatroniNodesProperties;
import org.diploma.service.DebeziumService;
import org.diploma.service.PatroniStateService;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatroniStateServiceImpl implements PatroniStateService {

    private final PatroniNodesProperties patroniNodesProperties;
    private final DebeziumService debeziumService;

    @Override
    public void handleLeaderChangeEvent(LeaderChangeEventInformationRequestDto requestDto) {
        log.info("PatroniStateServiceImpl: Происходит смена кластера патрони. Данные запроса: {}", requestDto.toString());
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String connectorName = patroniNodesProperties.getName() + "-connector";
        PatroniNodeDto newLeaderProperties = null;
        for (PatroniNodeDto node : patroniNodesProperties.getNodes()) {
            if (node.name().equals(requestDto.newLeaderName())) {
                newLeaderProperties = node;
                break;
            }
        }

        if (newLeaderProperties == null) {
            log.info("Данные кластера {} не найдены!", newLeaderProperties);
            throw new RuntimeException("Данные кластера не найдены!");
        }

        CreateDebeziumConnectorRequestDto createDebeziumConnectorRequestDto = new CreateDebeziumConnectorRequestDto(
                connectorName,
                new CreateDebeziumConnectorConfigRequestDto(
                        "io.debezium.connector.postgresql.PostgresConnector",
                        newLeaderProperties.host(),
                        newLeaderProperties.port(),
                        "postgres",
                        "postgres",
                        "postgres",
                        "databaseServerNameTest",
                        "public.example",
                        "testPrefix",
                        "true",
                        "1",
                        "1",
                        "pgoutput",
                        "always"
                )
        );

        List<String> connectors = debeziumService.getAllConnectors();
        if (connectors != null && connectors.contains(connectorName)) {
            debeziumService.deleteConnector(connectorName);
        }

        log.info("Создаём коннектор: {}", createDebeziumConnectorRequestDto);

        debeziumService.createConnector(createDebeziumConnectorRequestDto);
    }
}
