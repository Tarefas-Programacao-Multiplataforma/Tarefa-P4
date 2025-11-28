package org.example.producer.event;

import org.example.producer.entity.Mensagem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Component
public class MensagemEventProducer {
    @Value("${spring.kafka.topic}")
    private String topic;

    private final KafkaTemplate<String, Mensagem> kafkaTemplate;
    public MensagemEventProducer(KafkaTemplate<String, Mensagem> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviar(Mensagem mensagem) throws ExecutionException, InterruptedException, TimeoutException {
        kafkaTemplate.send(topic, UUID.randomUUID().toString(), mensagem).get(5000, TimeUnit.MILLISECONDS);
    }
}
