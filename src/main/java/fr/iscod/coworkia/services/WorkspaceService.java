package fr.iscod.coworkia.services;

import fr.iscod.coworkia.dtos.mappers.WorkspaceMapper;
import fr.iscod.coworkia.dtos.requests.WorkspacePatchRequest;
import fr.iscod.coworkia.dtos.requests.WorkspaceRequest;
import fr.iscod.coworkia.dtos.projections.WorkspaceBookingCount;
import fr.iscod.coworkia.dtos.responses.WorkspaceOccupancyResponse;
import fr.iscod.coworkia.dtos.responses.WorkspaceResponse;
import fr.iscod.coworkia.entities.Office;
import fr.iscod.coworkia.entities.Workspace;
import fr.iscod.coworkia.exceptions.ResourceNotFoundException;
import fr.iscod.coworkia.interfaces.repositories.BookingRepository;
import fr.iscod.coworkia.interfaces.repositories.OfficeRepository;
import fr.iscod.coworkia.interfaces.repositories.WorkspaceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final OfficeRepository officeRepository;
    private final WorkspaceMapper workspaceMapper;
    private final BookingRepository bookingRepository;
    private final Clock clock;

    public WorkspaceService(WorkspaceRepository workspaceRepository,
                            OfficeRepository officeRepository,
                            WorkspaceMapper workspaceMapper,
                            BookingRepository bookingRepository,
                            Clock clock) {
        this.workspaceRepository = workspaceRepository;
        this.officeRepository = officeRepository;
        this.workspaceMapper = workspaceMapper;
        this.bookingRepository = bookingRepository;
        this.clock = clock;
    }

    public List<WorkspaceResponse> findAll() {
        return workspaceRepository.findAll().stream().map(workspaceMapper::toResponse).toList();
    }

    public List<WorkspaceResponse> findAllByOffice(UUID officeId) {
        if (!officeRepository.existsById(officeId)) {
            throw new ResourceNotFoundException("Office", officeId);
        }
        return workspaceRepository.findAllByOfficeId(officeId).stream()
                .map(workspaceMapper::toResponse)
                .toList();
    }

    public List<WorkspaceOccupancyResponse> occupancyByOffice(UUID officeId, LocalDate date) {
        if (!officeRepository.existsById(officeId)) {
            throw new ResourceNotFoundException("Office", officeId);
        }

        LocalDate day = date != null ? date : LocalDate.now(clock);

        Map<UUID, Long> bookedByWorkspace = bookingRepository.countByWorkspace(officeId, day).stream()
                .collect(Collectors.toMap(WorkspaceBookingCount::workspaceId, WorkspaceBookingCount::booked));

        return workspaceRepository.findAllByOfficeId(officeId).stream()
                .map(workspace -> {
                    long booked = bookedByWorkspace.getOrDefault(workspace.getId(), 0L);
                    int total = workspace.getCapacity();
                    int rate = total == 0 ? 0 : (int) Math.round(booked * 100.0 / total);
                    return new WorkspaceOccupancyResponse(workspace.getId(), day, booked, total, rate);
                })
                .toList();
    }

    public WorkspaceResponse findById(UUID id) {
        return workspaceMapper.toResponse(getOrThrow(id));
    }

    @Transactional
    public UUID create(UUID officeId, WorkspaceRequest request) {
        Office office = officeRepository.findById(officeId)
                .orElseThrow(() -> new ResourceNotFoundException("Office", officeId));
        return workspaceRepository.save(workspaceMapper.toEntity(request, office)).getId();
    }

    @Transactional
    public void update(UUID id, WorkspaceRequest request) {
        workspaceMapper.applyUpdate(getOrThrow(id), request);
    }

    @Transactional
    public void partialUpdate(UUID id, WorkspacePatchRequest request) {
        workspaceMapper.applyPatch(getOrThrow(id), request);
    }

    @Transactional
    public void delete(UUID id) {
        workspaceRepository.delete(getOrThrow(id));
    }

    private Workspace getOrThrow(UUID id) {
        return workspaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workspace", id));
    }
}