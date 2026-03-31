package lsdi.IndoorBackend.controllers;

import jakarta.validation.Valid;
import lsdi.IndoorBackend.common.ApiPaths;
import lsdi.IndoorBackend.dtos.OrganizationDTO;
import lsdi.IndoorBackend.services.InferenceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.OFFLINE)
public class TrainingDataController {

    private final InferenceService inferenceService;

    public TrainingDataController(InferenceService inferenceService) {
        this.inferenceService = inferenceService;
    }

    @PostMapping
    public ResponseEntity<String> addEnvironmentIndoorTrainingData(@Valid @RequestBody OrganizationDTO organizationDTO) {
        inferenceService.saveOrganizationIndoorTraining(organizationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("created");
    }

    @GetMapping(ApiPaths.ORGANIZATION_ID)
    public ResponseEntity<OrganizationDTO> getOrganizationIndoorTrainingData(
            @PathVariable Long organizationId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(
                inferenceService.getIndoorInferenceById(organizationId)
        );
    }
}
