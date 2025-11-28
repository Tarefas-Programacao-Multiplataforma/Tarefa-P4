package org.example.producer.controller;

import org.example.producer.entity.Mensagem;
import org.example.producer.event.MensagemEventProducer;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {
    private final MensagemEventProducer producer;

    public MensagemController(MensagemEventProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void enviarMensagem(@RequestBody String conteudo) {
        try {
            producer.enviar(new Mensagem(conteudo));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao enviar mensagem para o Kafka", e);
        }
    }


}
