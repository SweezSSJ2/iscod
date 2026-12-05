package fr.iscod.coworkia.dtos.requests;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

public record BookingRequest(
        @NotNull UUID computerId,
        @NotEmpty Set<@NotNull LocalDate> dates
) {}