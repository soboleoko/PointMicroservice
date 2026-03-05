package com.example.point_service.pub_sub;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PointsEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishPointsAdded(PointsAddedEvent event) {
        log.info("Publishing PointsAddedEvent: {}", event);
        kafkaTemplate.send("points.added", event.getUserId().toString(), event);
    }

    public void publishPointsRedeemed(PointsRedeemedEvent event) {
        log.info("Publishing PointsRedeemedEvent: {}", event);
        kafkaTemplate.send("points.redeemed", event.getUserId().toString(), event);
    }
}
