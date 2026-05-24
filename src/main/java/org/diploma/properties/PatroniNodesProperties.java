package org.diploma.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "integration.patroni")
@Data
public class PatroniNodesProperties {

    String name;

    List<PatroniNodeDto> nodes;
}
