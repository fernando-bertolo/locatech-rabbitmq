package org.bertolo.locatechrabbitmq.service;

import org.bertolo.locatechrabbitmq.configuration.RabbitMQConfig;
import org.bertolo.locatechrabbitmq.dto.CancellationReservationDTO;
import org.bertolo.locatechrabbitmq.dto.NewReservationDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ReservationPublisherService {
    private final RabbitTemplate rabbitTemplate;

    public ReservationPublisherService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }


    public void sendNewReservation(NewReservationDTO reservation) {
        this.rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_NEW, reservation);
    }

    public void sendCancellationReservation(CancellationReservationDTO reservation) {
        this.rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_CANCELLED, reservation);
    }

}
