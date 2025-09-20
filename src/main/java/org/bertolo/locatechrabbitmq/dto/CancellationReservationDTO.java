package org.bertolo.locatechrabbitmq.dto;

public record CancellationReservationDTO (
        String reservationId,
        String clientName,
        String reason
){
}
