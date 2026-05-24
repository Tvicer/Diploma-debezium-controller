package org.diploma.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.diploma.integration.feign.DebeziumFeignClient;
import org.diploma.integration.feign.dto.CreateDebeziumConnectorRequestDto;
import org.diploma.service.DebeziumService;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DebeziumServiceImpl implements DebeziumService {

    private final DebeziumFeignClient debeziumFeignClient;

    @Override
    public String getConnectorStatusByName(String name) {
        return debeziumFeignClient.getConnectorStatusByName(name);
    }

    @Override
    public List<String> getAllConnectors() {
        return debeziumFeignClient.getAllConnectors();
    }

    @Override
    public String createConnector(CreateDebeziumConnectorRequestDto connectorConfig) {
        log.debug("Создаём коннектор: {}", connectorConfig);
        return debeziumFeignClient.createConnector(connectorConfig);
    }

    @Override
    public void deleteConnector(String connectorName) {
        log.info("Удаляем коннектор Debezium {}", connectorName);
        debeziumFeignClient.deleteConnector(connectorName);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        log.info("Коннектор '{}' успешно удалён", connectorName);
    }
}
