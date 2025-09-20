package org.bertolo.locatechrabbitmq.consumer;

import org.bertolo.locatechrabbitmq.configuration.RabbitMQConfig;
import org.bertolo.locatechrabbitmq.dto.CancellationReservationDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
public class CancellationConsumer {
    private final Logger log = Logger.getLogger(this.getClass().getName());

    @RabbitListener(queues = RabbitMQConfig.REFUND_QUEUE)
    public void processCancellation(CancellationReservationDTO reservation) {
        this.log.info("Processing cancellation: " + reservation);
    }
}
