package fr.iscod.coworkia.controllers.user;

import fr.iscod.coworkia.dtos.responses.OfficeInfoResponse;
import fr.iscod.coworkia.dtos.responses.OfficeResponse;
import fr.iscod.coworkia.services.OfficeService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/offices")
public class OfficeController {

    private final OfficeService officeService;

    public OfficeController(OfficeService officeService) {
        this.officeService = officeService;
    }

    @Operation(summary = "Récupérer un espace de coworking avec ses zones")
    @GetMapping("/{id}")
    public OfficeInfoResponse findById(@PathVariable UUID id) {
        return officeService.findById(id);
    }

    @Operation(summary = "Lister les espaces de coworking")
    @GetMapping
    public List<OfficeResponse> findAll() {
        return officeService.findAll();
    }
}
