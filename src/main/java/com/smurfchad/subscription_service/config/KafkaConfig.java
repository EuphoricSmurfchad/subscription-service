package com.smurfchad.subscription_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic clearCacheTopic(
            @Value("${app.kafka.topics.partitions}") Integer countPartitions,
            @Value("${app.kafka.topics.replicas}") Integer countReplicas,
            @Value("${app.kafka.topics.clear-cache-topic}") String topicName
        ) {
        return TopicBuilder.name(topicName)
                .partitions(countPartitions)
                .replicas(countReplicas)
                .config(TopicConfig.RETENTION_MS_CONFIG, "86400000")
                .config(TopicConfig.RETENTION_BYTES_CONFIG, "524288000")
                .build();
    }
}
