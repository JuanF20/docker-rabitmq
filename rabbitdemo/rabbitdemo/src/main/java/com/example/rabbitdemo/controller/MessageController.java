package com.example.rabbitdemo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rabbitdemo.service.MessageService;

@RestController
@RequestMapping("/mensajes")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public String enviar(@RequestBody String mensaje) {

        messageService.sendMessage(mensaje);

        return "Mensaje enviado a RabbitMQ";
    }
}