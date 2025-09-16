package br.dev.sant.user_api.components;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.dev.sant.user_api.dtos.UserMessage;

@Component
public class RabbitMQConsumerComponent {

	@Autowired
	MailSenderComponent mailSenderComponent;
	@Autowired
	ObjectMapper objectMapper;

	@RabbitListener(queues = "users")
	public void consume(@Payload String payload) {

		try {

			// lendo os dados do usuário obtido da fila.
			var user = objectMapper.readValue(payload, UserMessage.class);

			enviarMensagemDeBoasVindas(user);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void enviarMensagemDeBoasVindas(UserMessage user) {
		var to = user.getEmail();
		var subject = "Parabéns " + user.getName() + ", sua conta foi criada com sucesso no SGA.";
		var body = """
				  <!DOCTYPE html>
				  <html>
				  <head>
				      <meta charset="UTF-8" />
				      <title>Bem-vindo(a) ao SGA</title>
				  </head>
				  <body style="font-family: Arial, sans-serif; background-
				color: #f7f7f7; padding: 20px;">
				      <table align="center" width="600" cellpadding="0"
				cellspacing="0" style="background-color: #ffffff; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1);">
				          <tr>
				              <td style="text-align: center;">
				                  <h1 style="color: #0A6EBD;">Seja bem-
				vindo(a), %s!</h1>
				                  <p style="font-size: 16px; color:
				#333333;">Estamos muito felizes em ter você conosco no SGA.</p>
				                  <p style="font-size: 16px; color:
				#333333;">Sua conta foi criada com sucesso e agora você já pode começar a utilizar todos os nossos serviços.</p>
				                  <p style="margin-top: 24px;">Qualquer
				dúvida, estamos à disposição para te ajudar.</p>
				                  <a
				href="https://www.sant.dev.br" style="display: inline-block; padding: 12px 24px; background-color: #0A6EBD; color: #ffffff; text-decoration: none; border-radius: 4px; margin-top: 24px;">Acessar agora</a>
				                  <p style="font-size: 14px; color:
				#777777; margin-top: 24px;">Renan Santana</p>
				              </td>
				          </tr>
				      </table>
				  </body>
				  </html>
				  """
				.formatted(user.getName());

		mailSenderComponent.send(to, subject, body, true);
	}
}
