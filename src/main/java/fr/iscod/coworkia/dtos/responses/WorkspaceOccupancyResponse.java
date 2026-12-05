package fr.iscod.coworkia.dtos.responses;

import java.time.LocalDate;
import java.util.UUID;

public record WorkspaceOccupancyResponse(
        UUID workspaceId,
        LocalDate date,
        long booked,
        int total,
        int rate
) {}
