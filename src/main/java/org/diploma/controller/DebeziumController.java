package org.diploma.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.diploma.api.DebeziumApi;
import org.diploma.integration.feign.dto.CreateDebeziumConnectorRequestDto;
import org.diploma.service.DebeziumService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class DebeziumController implements DebeziumApi {

    private final DebeziumService debeziumService;

    @Override
    public ResponseEntity<String> getConnectorStatusByName(String name) {
        return ResponseEntity.ok(debeziumService.getConnectorStatusByName(name));
    }

    @Override
    public ResponseEntity<List<String>> getAllConnectors() {
        return ResponseEntity.ok(debeziumService.getAllConnectors());
    }

    @Override
    public ResponseEntity<String> createConnector(CreateDebeziumConnectorRequestDto connectorConfig) {
        log.info("REST request to create connector: {}", connectorConfig);
        String result = debeziumService.createConnector(connectorConfig);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @Override
    public ResponseEntity<Void> deleteConnector(String connectorName) {
        log.info("REST request to delete connector: {}", connectorName);
        debeziumService.deleteConnector(connectorName);
        return ResponseEntity.noContent().build();
    }
}
