package tn.esprit.autoloc.autolocapi.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.service.IMaintenanceService;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.autolocapi.web.mapper.MaintenanceMapper;

import java.util.List;

@RestController
@RequestMapping("maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;
    private final IVehiculeService vehiculeService;
    private final MaintenanceMapper maintenanceMapper;

    @GetMapping
    public List<MaintenanceDTO> findAll() {
        return maintenanceMapper.toDtoList(maintenanceService.findAll());
    }

    @GetMapping("{id}")
    public MaintenanceDTO findById(@PathVariable Long id) {
        return maintenanceMapper.toDto(maintenanceService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDTO create(@Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceMapper.toDto(maintenanceService.create(toEntity(dto)));
    }

    @PutMapping("{id}")
    public MaintenanceDTO update(@PathVariable Long id, @Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceMapper.toDto(maintenanceService.update(id, toEntity(dto)));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        maintenanceService.deleteById(id);
    }

    /** Convertit le DTO et résout le véhicule (404 si l'identifiant n'existe pas). */
    private Maintenance toEntity(MaintenanceDTO dto) {
        Maintenance maintenance = maintenanceMapper.toEntity(dto);
        maintenance.setVehicule(vehiculeService.findById(dto.getVehiculeId()));
        return maintenance;
    }
}
