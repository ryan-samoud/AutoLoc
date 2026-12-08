package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Vehicules", description = "Gestion des véhicules")
@RequiredArgsConstructor
@RestController
@RequestMapping("vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeMapper.toDtoList(vehiculeService.findAll());
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{id}")
    public VehiculeDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO vehicule) {
        return vehiculeMapper.toDto(vehiculeService.create(vehiculeMapper.toEntity(vehicule)));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @PutMapping("/{id}")
    public VehiculeDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                              @Valid @RequestBody VehiculeDTO vehicule) {
        return vehiculeMapper.toDto(vehiculeService.update(id, vehiculeMapper.toEntity(vehicule)));
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("desaffecter/{id}")
    public VehiculeDTO desaffecter(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.desaffecter(id));
    }

    @PutMapping("affecter/{id}/{idAgence}")
    public VehiculeDTO affecter(@PathVariable Long id, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.affecter(id, idAgence));
    }

    @PutMapping("{id}/equipement/{idEquipement}")
    public VehiculeDTO affecterequipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.affecterequipement(id, idEquipement));
    }

    @GetMapping("tarif")
    public List<VehiculeDTO> findByTarifMinimum(@RequestParam BigDecimal min) {
        return vehiculeMapper.toDtoList(vehiculeService.findByTarifMinimum(min));
    }

    @GetMapping("immatriculation/{immatriculation}")
    public VehiculeDTO findByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeMapper.toDto(vehiculeService.findByImmatriculation(immatriculation));
    }

    @GetMapping("effectif-agence")
    public List<VehiculeDTO> findByEffectifAgence(@RequestParam Integer min) {
        return vehiculeMapper.toDtoList(vehiculeService.findByEffectifAgence(min));
    }

    @GetMapping("marques")
    public List<String> findMarques() {
        return vehiculeService.findMarques();
    }

    @GetMapping("tarif-superieur-moyenne")
    public List<VehiculeDTO> findTarifSuperieurMoyenne() {
        return vehiculeMapper.toDtoList(vehiculeService.findTarifSuperieurMoyenne());
    }

    @PostMapping("defaut")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO ajouterParDefaut() {
        return vehiculeMapper.toDto(vehiculeService.ajouterParDefaut());
    }
}
