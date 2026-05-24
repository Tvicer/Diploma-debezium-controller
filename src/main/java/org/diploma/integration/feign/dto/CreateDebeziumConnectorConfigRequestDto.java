package org.diploma.integration.feign.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateDebeziumConnectorConfigRequestDto(

        @JsonProperty("connector.class")
        String connectorClass,

        @JsonProperty("database.hostname")
        String databaseHostname,

        @JsonProperty("database.port")
        String databasePort,

        @JsonProperty("database.user")
        String databaseUser,

        @JsonProperty("database.password")
        String databasePassword,

        @JsonProperty("database.dbname")
        String databaseDbname,

        @JsonProperty("database.server.name")
        String databaseServerName,

        @JsonProperty("table.include.list")
        String tableIncludeList,

        @JsonProperty("topic.prefix")
        String topicPrefix,

        @JsonProperty("topic.creation.enable")
        String topicCreationEnable,

        @JsonProperty("topic.creation.default.replication.factor")
        String topicCreationDefaultReplicationFactor,

        @JsonProperty("topic.creation.default.partitions")
        String topicCreationDefaultPartitions,

        @JsonProperty("plugin.name")
        String pluginName,

        @JsonProperty("snapshot.mode")
        String snapshotMode
) {
}
