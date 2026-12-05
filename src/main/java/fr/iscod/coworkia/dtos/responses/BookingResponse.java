package fr.iscod.coworkia.dtos.responses;

import java.time.LocalDate;
import java.util.UUID;

public record BookingResponse(
        UUID id,
        UUID computerId,
        LocalDate date
) {}