package fr.iscod.coworkia.controllers.user;

import fr.iscod.coworkia.dtos.responses.WorkspaceResponse;
import fr.iscod.coworkia.services.WorkspaceService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    public WorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @Operation(summary = "Récupérer une zone")
    @GetMapping("/workspaces/{id}")
    public WorkspaceResponse findById(@PathVariable UUID id) {
        return workspaceService.findById(id);
    }

    @Operation(summary = "Lister les zones d'un espace de coworking")
    @GetMapping("/offices/{officeId}/workspaces")
    public List<WorkspaceResponse> findAllByOffice(@PathVariable UUID officeId) {
        return workspaceService.findAllByOffice(officeId);
    }

    @Operation(summary = "Lister toutes les zones")
    @GetMapping("/workspaces")
    public List<WorkspaceResponse> findAll() {
        return workspaceService.findAll();
    }
}
