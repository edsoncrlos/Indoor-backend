package lsdi.IndoorBackend.controllers;

import jakarta.validation.Valid;
import lsdi.IndoorBackend.common.ApiPaths;
import lsdi.IndoorBackend.dtos.InferenceIndoorEnvironmentDTO;
import lsdi.IndoorBackend.dtos.OrganizationHierarchyLocationDTO;
import lsdi.IndoorBackend.services.InferenceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.ONLINE)
public class InferenceResultController {

    private final InferenceService inferenceService;

    public InferenceResultController(InferenceService inferenceService) {
        this.inferenceService = inferenceService;
    }

    @PostMapping
    public ResponseEntity<String> addIndoorInference(@Valid @RequestBody InferenceIndoorEnvironmentDTO inferenceDTO) {
        inferenceService.addInference(inferenceDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("created");
    }

    @GetMapping(ApiPaths.USER_LAST)
    public ResponseEntity<OrganizationHierarchyLocationDTO> getUserLastInference(@PathVariable Long userId) {
        OrganizationHierarchyLocationDTO organizationHierarchyLocationDTO = inferenceService
                .getUserLastLocation(userId);

        return ResponseEntity.status(HttpStatus.OK).body(organizationHierarchyLocationDTO);
    }
}
