package org.diploma.service;

import org.diploma.integration.feign.dto.CreateDebeziumConnectorRequestDto;

import java.util.List;

/**
 * Сервис взаимодействия с Debezium.
 */
public interface DebeziumService {

    /**
     * Получить информацию о коннекторе по имени в Debezium.
     */
    String getConnectorStatusByName(String name);

    /**
     * Получить информацию о всех коннекторах в Debezium.
     */
    List<String> getAllConnectors();

    /**
     * Создать новый коннектор.
     *
     * @param connectorConfig конфигурация коннектора
     * @return ответ от Debezium
     */
    String createConnector(CreateDebeziumConnectorRequestDto connectorConfig);

    /**
     * Удалить коннектор.
     *
     * @param connectorName имя коннектора
     */
    void deleteConnector(String connectorName);
}
