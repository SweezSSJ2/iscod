package fr.iscod.coworkia.dtos.mappers;

import fr.iscod.coworkia.dtos.responses.BookingResponse;
import fr.iscod.coworkia.entities.Booking;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookingMapper {

    public BookingResponse toResponse(Booking b) {
        return new BookingResponse(b.getId(), b.getComputer().getId(), b.getBookingDate());
    }

    public List<BookingResponse> toResponses(List<Booking> bookings) {
        return bookings.stream().map(this::toResponse).toList();
    }
}
