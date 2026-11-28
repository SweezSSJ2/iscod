package fr.iscod.coworkia.controllers.user;

import fr.iscod.coworkia.dtos.responses.ComputerResponse;
import fr.iscod.coworkia.services.ComputerService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class ComputerController {

    private final ComputerService computerService;

    public ComputerController(ComputerService computerService) {
        this.computerService = computerService;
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
}
