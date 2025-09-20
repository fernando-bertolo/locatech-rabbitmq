package org.bertolo.locatechrabbitmq.controller;

import org.bertolo.locatechrabbitmq.dto.CancellationReservationDTO;
import org.bertolo.locatechrabbitmq.dto.NewReservationDTO;
import org.bertolo.locatechrabbitmq.service.ReservationPublisherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationPublisherService reservationPublisherService;

    public ReservationController(ReservationPublisherService reservationPublisherService) {
        this.reservationPublisherService = reservationPublisherService;
    }


    @PostMapping("/new")
    public ResponseEntity<String> newReservation(@RequestBody NewReservationDTO reservationDTO) {
        this.reservationPublisherService.sendNewReservation(reservationDTO);
        return ResponseEntity.ok("New reservation sent");
    }

    @PostMapping("/cancel")
    public ResponseEntity<String> cancelReservation(@RequestBody CancellationReservationDTO reservationDTO) {
        this.reservationPublisherService.sendCancellationReservation(reservationDTO);
        return ResponseEntity.ok("Cancellation reservation sent");
    }
}
