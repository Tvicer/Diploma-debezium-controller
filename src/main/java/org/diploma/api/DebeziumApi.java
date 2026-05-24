package org.diploma.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.diploma.integration.feign.dto.CreateDebeziumConnectorRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * API для управляения Debezium.
 */
@Tag(name = "API для управляения Debezium.")
@RequestMapping("/api/v1/debezium/connectors")
public interface DebeziumApi {

    /**
     * Получить информацию о коннекторе по имени в Debezium.
     */
    @Operation(
            summary = "Получить информацию о коннекторе по имени в Debezium."
    )
    @GetMapping("/{name}")
    ResponseEntity<String> getConnectorStatusByName(@PathVariable String name);

    /**
     * Получить информацию о всех коннекторах в Debezium.
     */
    @Operation(
            summary = "Получить информацию о всех коннекторах в Debezium."
    )
    @GetMapping
    ResponseEntity<List<String>> getAllConnectors();

    /**
     * Создать новый коннектор в Debezium.
     *
     * @param connectorConfig конфигурация коннектора в формате JSON
     */
    @Operation(
            summary = "Создать новый коннектор в Debezium.",
            description = "Создает коннектор с указанным именем и конфигурацией"
    )
    @PostMapping("/create")
    ResponseEntity<String> createConnector(@RequestBody CreateDebeziumConnectorRequestDto connectorConfig);

    /**
     * Удалить коннектор Debezium.
     *
     * @param connectorName имя коннектора для удаления
     */
    @Operation(
            summary = "Удалить коннектор из Debezium.",
            description = "Удаляет коннектор с указанным именем и все связанные с ним данные"
    )
    @DeleteMapping("/connectors/{connectorName}")
    ResponseEntity<Void> deleteConnector(@PathVariable String connectorName);
}
