package com.pblgllgs.emailservice.consumer;

import com.pblgllgs.emailservice.dto.EmailDto;
import com.pblgllgs.emailservice.dto.OrderEvent;
import com.pblgllgs.emailservice.service.EmailSender;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderConsumer.class);
    private final EmailSender emailSender;

    @RabbitListener(queues = "${rabbitmq.queue.email.name}")
    public void consume(OrderEvent orderEvent) throws MessagingException {
        LOGGER.info(String.format("Order event received => %s", orderEvent.toString()));
        EmailDto emailDto = EmailDto
                .builder()
                .order(orderEvent.getOrder())
                .to(orderEvent.getOrder().getEmail())
                .cc("pbl.gllgs@outlool.cl")
                .subject("This is a subject")
                .text("this is a body with id: "+ orderEvent.getOrder().getOrderId())
                .build();
        emailSender.sendEmail(emailDto);
    }
}