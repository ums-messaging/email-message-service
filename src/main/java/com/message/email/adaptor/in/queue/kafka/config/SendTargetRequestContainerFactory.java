package com.message.email.adaptor.in.queue.kafka.config;

import com.message.email.adaptor.in.queue.kafka.payload.SendRequestPayload;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class SendTargetRequestContainerFactory {
    private final KafkaProperties properties;

    @Bean
    public ConsumerFactory<String, SendRequestPayload> sendTargetRequestConsumerFactory() {
        Map<String, Object> props = new HashMap<>(properties.buildConsumerProperties());

        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
//        props.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, 100);

        JsonDeserializer<SendRequestPayload> valueDeserializer = new JsonDeserializer<>(SendRequestPayload.class);
        valueDeserializer.addTrustedPackages("com.ums.schedule");

        return new DefaultKafkaConsumerFactory<>(
                props,
                new StringDeserializer(),
                valueDeserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, SendRequestPayload>
    sendTargetRequestKafkaListenerContainerFactory() {
        ConsumerFactory<String, SendRequestPayload> factory = sendTargetRequestConsumerFactory();
        ConcurrentKafkaListenerContainerFactory<String, SendRequestPayload> listenerFactory = new ConcurrentKafkaListenerContainerFactory<>();
        listenerFactory.setConsumerFactory(factory);
        listenerFactory.getContainerProperties()
                .setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);
        listenerFactory.setBatchListener(false);
        return listenerFactory;
    }
}
