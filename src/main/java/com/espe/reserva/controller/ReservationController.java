package com.espe.reserva.controller;

import com.espe.reserva.model.ReservationEvent;
import com.espe.reserva.util.ReservationFilters;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ReservationEvent> streamReservations() {

        ReservationEvent defaultReservation = new ReservationEvent(
                "999", "Pasajero Default", 100.0, List.of("soporte@espe.edu.ec")
        );

        return Flux.just(
                        new ReservationEvent("1", "Carlos", 150.0, List.of("carlos@mail.com")),
                        new ReservationEvent("2", "Ana", -20.0, List.of("ana@mail.com")),
                        new ReservationEvent("3", "Luis", 200.0, List.of("luis@mail.com")),
                        new ReservationEvent("4", "Marta", 300.0, List.of()),
                        new ReservationEvent("5", "Pedro", 180.0, List.of("pedro@mail.com"))
                )
                .delayElements(Duration.ofSeconds(1))
                .filter(ReservationFilters.IS_VALID_RESERVATION)
                .doOnNext(ReservationFilters.LOG_EVENT)
                .defaultIfEmpty(defaultReservation);
    }
}