package org.bertolo.locatechrabbitmq.dto;

public record NewReservationDTO(
        String reservationId,
        String clientName,
        String vehicleId
) {
}
