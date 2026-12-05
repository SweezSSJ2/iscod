package fr.iscod.coworkia.controllers.user;

import fr.iscod.coworkia.dtos.responses.ComputerResponse;
import fr.iscod.coworkia.services.BookingService;
import fr.iscod.coworkia.services.ComputerService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
public class ComputerController {

    private final ComputerService computerService;
    private final BookingService bookingService;

    public ComputerController(ComputerService computerService, BookingService bookingService) {
        this.computerService = computerService;
        this.bookingService = bookingService;
    }

    @Operation(summary = "Lister tous les postes")
    @GetMapping("/computers")
    public List<ComputerResponse> findAll() {
        return computerService.findAll();
    }

    @Operation(summary = "Lister les postes d'une zone")
    @GetMapping("/workspaces/{workspaceId}/computers")
    public List<ComputerResponse> findAllByWorkspace(@PathVariable UUID workspaceId) {
        return computerService.findAllByWorkspace(workspaceId);
    }

    @GetMapping("/computers/{id}/bookings")
    public List<LocalDate> bookedDates(
            @PathVariable("id") UUID computerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from) {
        return bookingService.findBookedDatesFrom(computerId, from);
    }
}
