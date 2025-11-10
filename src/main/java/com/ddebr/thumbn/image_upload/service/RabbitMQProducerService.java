package com.ddebr.thumbn.image_upload.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.ddebr.thumbn.image_upload.model.RabbitMQConfig;

@Service
public class RabbitMQProducerService {
	
	private final RabbitTemplate rabbitTemplate;

    public RabbitMQProducerService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public Boolean sendMessage(String message) {
    	try {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY, message);
    	} catch(Exception ex) {
    		return Boolean.FALSE;
    	}
    	return Boolean.TRUE;
    }

}
