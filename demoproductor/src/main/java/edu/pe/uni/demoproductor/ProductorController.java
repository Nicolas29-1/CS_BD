package edu.pe.uni.demoproductor;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

@RestController 
public class ProductorController {

    @Autowired 
    JmsTemplate jmsTemplate;

    @PostMapping("/enviaracola")
    public Map<String, Object> enviarMensajeACola(@RequestBody Map<String, Object> entity) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(entity);
        jmsTemplate.convertAndSend("cola.demo", json);
        System.out.println(">>> Mensaje enviado correctamente a Cola P2P");
        return entity;
    }
}