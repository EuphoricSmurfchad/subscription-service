package com.smurfchad.subscription_service.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.smurfchad.subscription_service.event.ClearCacheEvent;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class Scheduler {

    private final UserService service;
    private final KafkaTemplate<Object, Object> kafkaTemplate;
    
    @Value("${app.kafka.clear-cache-topic}")
    private String topicName;

    @Scheduled(fixedDelay = 100000000)
    public void checkAllPaidSubscribers() {
        service.checkAllPaidSubscribers().stream()
                .map(x -> new ClearCacheEvent(x))
                .forEach(x -> kafkaTemplate.send(topicName, x.login(), x));

    }

}
