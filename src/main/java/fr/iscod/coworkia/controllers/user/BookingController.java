package fr.iscod.coworkia.controllers.user;

import fr.iscod.coworkia.dtos.mappers.BookingMapper;
import fr.iscod.coworkia.dtos.requests.BookingRequest;
import fr.iscod.coworkia.dtos.responses.BookingResponse;
import fr.iscod.coworkia.entities.Booking;
import fr.iscod.coworkia.entities.InternalUser;
import fr.iscod.coworkia.services.BookingService;
import fr.iscod.coworkia.services.InternalUserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final InternalUserService userService;
    private final BookingMapper bookingMapper;

    public BookingController(BookingService bookingService, InternalUserService userService, BookingMapper bookingMapper) {
        this.bookingService = bookingService;
        this.userService = userService;
        this.bookingMapper = bookingMapper;
    }

    @PostMapping
    @Operation(summary = "Réserver un poste sur un ou plusieurs jours")
    @ResponseStatus(HttpStatus.CREATED)
    public List<BookingResponse> book(
            @Valid @RequestBody BookingRequest request, Authentication authentication) {
        InternalUser user = userService.getByUsername(authentication.getName());
        List<Booking> created = bookingService.book(user, request.computerId(), request.dates());
        return bookingMapper.toResponses(created);
    }
}
