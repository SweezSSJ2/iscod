package fr.iscod.coworkia.controllers.admin;

import fr.iscod.coworkia.dtos.requests.WorkspacePatchRequest;
import fr.iscod.coworkia.dtos.requests.WorkspaceRequest;
import fr.iscod.coworkia.dtos.responses.WorkspaceOccupancyResponse;
import fr.iscod.coworkia.services.WorkspaceService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/admin")
public class AdminWorkspaceController {

    private final WorkspaceService workspaceService;

    public AdminWorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @Operation(summary = "Créer une zone dans un espace de coworking")
    @PostMapping("/offices/{officeId}/workspaces")
    @ResponseStatus(HttpStatus.CREATED)
    public UUID create(@PathVariable UUID officeId, @Valid @RequestBody WorkspaceRequest request) {
        return workspaceService.create(officeId, request);
    }

    @Operation(summary = "Taux d'occupation des zones d'un espace pour une journée (aujourd'hui par défaut)")
    @GetMapping("/offices/{officeId}/workspaces/occupancy")
    public List<WorkspaceOccupancyResponse> occupancy(
            @PathVariable UUID officeId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return workspaceService.occupancyByOffice(officeId, date);
    }

    @Operation(summary = "Modifier une zone")
    @PutMapping("/workspaces/{id}")
    public void update(@PathVariable UUID id, @Valid @RequestBody WorkspaceRequest request) {
        workspaceService.update(id, request);
    }

    @Operation(summary = "Modifier partiellement une zone")
    @PatchMapping("/workspaces/{id}")
    public void partialUpdate(@PathVariable UUID id, @Valid @RequestBody WorkspacePatchRequest request) {
        workspaceService.partialUpdate(id, request);
    }

    @Operation(summary = "Supprimer une zone")
    @DeleteMapping("/workspaces/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        workspaceService.delete(id);
    }
}
