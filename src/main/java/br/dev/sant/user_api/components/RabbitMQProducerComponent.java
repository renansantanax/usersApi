package br.dev.sant.user_api.components;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.dev.sant.user_api.dtos.UserMessage;

@Component
public class RabbitMQProducerComponent {
	@Autowired
	RabbitTemplate rabbitTemplate;
	@Autowired
	ObjectMapper objectMapper;
	@Autowired
	Queue queue;

	public void send(UserMessage userMessage) {
		try {
			var json = objectMapper.writeValueAsString(userMessage);
			rabbitTemplate.convertAndSend(queue.getName(), json);

		} catch (Exception e) {
			e.printStackTrace(); 
		}
	}
}