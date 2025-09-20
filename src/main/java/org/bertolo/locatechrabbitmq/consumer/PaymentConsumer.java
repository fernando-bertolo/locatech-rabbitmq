package org.bertolo.locatechrabbitmq.consumer;

import org.bertolo.locatechrabbitmq.configuration.RabbitMQConfig;
import org.bertolo.locatechrabbitmq.dto.NewReservationDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
public class PaymentConsumer {
    private final Logger log = Logger.getLogger(this.getClass().getName());

    @RabbitListener(queues = RabbitMQConfig.PAYMENT_QUEUE)
    public void processPayment(NewReservationDTO reservation) {
        this.log.info("Processing payment for new reservation: " + reservation);

    }
}
