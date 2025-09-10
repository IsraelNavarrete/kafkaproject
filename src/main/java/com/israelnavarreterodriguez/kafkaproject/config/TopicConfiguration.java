package com.israelnavarreterodriguez.kafkaproject.config;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;
import java.util.Map;

import static com.israelnavarreterodriguez.kafkaproject.config.ConfigConstants.BOOTSTRAP_ADDRESSES;
import static com.israelnavarreterodriguez.kafkaproject.config.ConfigConstants.GENERIC_TOPIC;

@Configuration
public class TopicConfiguration {

    @Bean
    public KafkaAdmin kafkaAdmin(){
        Map<String, Object> configs = new HashMap<>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_ADDRESSES);
        return new KafkaAdmin(configs);
    }

    @Bean
    public NewTopic topic1() {
        return new NewTopic(GENERIC_TOPIC, 1, (short) 1);
    }
}
