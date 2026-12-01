package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeMapper;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Vehicules", description = "Gestion des véhicules")
@RequiredArgsConstructor
@RestController
@RequestMapping("vehicules")
public class VehiculeController {

    private final VehiculeMapper vehiculeMapper;
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeMapper.toDTOList(vehiculeService.findAll());
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{id}")
    public VehiculeDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return vehiculeMapper.toDTO(vehiculeService.findById(id));
    }

    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@RequestBody @Valid VehiculeDTO vehicule) {
        return vehiculeMapper.toDTO(vehiculeService.create(vehiculeMapper.fromDTO(vehicule)));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @PutMapping("/{id}")
    public VehiculeDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                              @RequestBody @Valid VehiculeDTO vehicule) {
        return vehiculeMapper.toDTO(vehiculeService.update(id, vehiculeMapper.fromDTO(vehicule)));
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
        return vehiculeMapper.toDTO(vehiculeService.desaffecter(id));
    }

    @PutMapping("affecter/{id}/{idAgence}")
    public VehiculeDTO affecter(@PathVariable Long id,@PathVariable Long idAgence) {
        return vehiculeMapper.toDTO(vehiculeService.affecter(id,idAgence));
    }

    @PutMapping("affecterequipement/{id}/{idEqipement}")
    public VehiculeDTO affecterequipement(@PathVariable Long id,@PathVariable("idEqipement") Long idEquipement) {
        return vehiculeMapper.toDTO(vehiculeService.affecterequipement(id,idEquipement));
    }

    @Operation(summary = "Lister les véhicules dont le tarif journalier est >= une valeur")
    @ApiResponse(responseCode = "200", description = "Liste triée du plus grand au plus petit tarif")
    @ApiResponse(responseCode = "400", description = "Tarif invalide ou manquant")
    @GetMapping("/tarif")
    public List<VehiculeDTO> findByTarifMin(@RequestParam BigDecimal min) {
        return vehiculeMapper.toDTOList(vehiculeService.findByTarifMin(min));
    }
}
