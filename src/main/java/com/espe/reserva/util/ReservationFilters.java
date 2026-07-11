package com.espe.reserva.util;

import com.espe.reserva.model.ReservationEvent;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ReservationFilters {

    public static final Predicate<ReservationEvent> IS_VALID_RESERVATION = event ->
            event.getPrice() != null &&
                    event.getPrice() > 0 &&
                    event.getEmails() != null &&
                    !event.getEmails().isEmpty();

    public static final Consumer<ReservationEvent> LOG_EVENT = event ->
            System.out.println("Evento procesado -> ID: " + event.getId() +
                    " | Pasajero: " + event.getPassengerName() +
                    " | Precio: $" + event.getPrice());
}