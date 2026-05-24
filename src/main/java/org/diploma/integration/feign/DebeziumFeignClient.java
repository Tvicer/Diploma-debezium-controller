package org.diploma.integration.feign;

import org.diploma.integration.feign.dto.CreateDebeziumConnectorRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * Клиент для интеграции с Debezium.
 */
@FeignClient(name = "debezium-integration",
        url = "${integration.debezium.url}")
public interface DebeziumFeignClient {

    /**
     * Получить информацию о коннекторе по имени.
     */
    @GetMapping("/connectors/{name}/status")
    String getConnectorStatusByName(@PathVariable String name);

    /**
     * Получить список коннекторов.
     */
    @GetMapping("/connectors")
    List<String> getAllConnectors();

    /**
     * Создать новый коннектор.
     *
     * @param config конфигурация коннектора
     */
    @PostMapping("/connectors")
    String createConnector(@RequestBody CreateDebeziumConnectorRequestDto config);

    /**
     * Удалить коннектор.
     *
     * @param connectorName имя коннектора
     */
    @DeleteMapping("/connectors/{connectorName}")
    void deleteConnector(@PathVariable("connectorName") String connectorName);
}
