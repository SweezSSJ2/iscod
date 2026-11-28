package fr.iscod.coworkia.controllers.admin;

import fr.iscod.coworkia.dtos.requests.ComputerPatchRequest;
import fr.iscod.coworkia.dtos.requests.ComputerRequest;
import fr.iscod.coworkia.services.ComputerService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/admin/computers")
public class AdminComputerController {

    private final ComputerService computerService;

    public AdminComputerController(ComputerService computerService) {
        this.computerService = computerService;
    }

    @Operation(summary = "Créer un poste")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UUID create(@Valid @RequestBody ComputerRequest request) {
        return computerService.create(request);
    }

    @Operation(summary = "Modifier un poste")
    @PutMapping("/{id}")
    public void update(@PathVariable UUID id, @Valid @RequestBody ComputerRequest request) {
        computerService.update(id, request);
    }

    @Operation(summary = "Modifier partiellement un poste")
    @PatchMapping("/{id}")
    public void partialUpdate(@PathVariable UUID id, @Valid @RequestBody ComputerPatchRequest request) {
        computerService.partialUpdate(id, request);
    }

    @Operation(summary = "Supprimer un poste")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        computerService.delete(id);
    }
}
