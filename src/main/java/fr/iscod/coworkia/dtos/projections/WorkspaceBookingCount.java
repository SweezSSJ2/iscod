package fr.iscod.coworkia.dtos.projections;

import java.util.UUID;

public record WorkspaceBookingCount(UUID workspaceId, long booked) {}
