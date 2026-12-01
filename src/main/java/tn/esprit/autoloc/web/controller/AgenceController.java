package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.io.SimulerFactory;
import tn.esprit.autoloc.io.TypeRapport;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.service.ISimuler;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.dto.AgenceEmployesRequest;
import tn.esprit.autoloc.web.dto.AgenceMapper;
import tn.esprit.autoloc.web.dto.EmployeMapper;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences de location")
@RequiredArgsConstructor
@RestController
@RequestMapping("agences")
public class AgenceController {

    private final AgenceMapper agenceMapper;
    private final EmployeMapper employeMapper;
    private final IAgenceService agenceService;
    private final ISimuler simuler;
    private final SimulerFactory simulerFactory;

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences")
    @GetMapping
    public List<AgenceDTO> findall() {
        return agenceMapper.toDTOList(agenceService.findAll());
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/{id}")
    public AgenceDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return agenceMapper.toDTO(agenceService.findById(id));
    }

    @Operation(summary = "Ajouter une agence")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@RequestBody @Valid AgenceDTO agence) {
        return agenceMapper.toDTO(agenceService.create(agenceMapper.fromDTO(agence)));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @PutMapping("/{id}")
    public AgenceDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                            @RequestBody @Valid AgenceDTO agence) {
        return agenceMapper.toDTO(agenceService.update(id, agenceMapper.fromDTO(agence)));
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponse(responseCode = "204", description = "Agence supprimée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @Operation(summary = "Simuler la location des vehicules d'une agence")
    @ApiResponse(responseCode = "200", description = "Rapport de simulation")
    @ApiResponse(responseCode = "400", description = "Nombre de jours ou offre invalide")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/{id}/simulation")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre,
                          @RequestParam(defaultValue = "TEXTE") TypeRapport rapport) {
        return simulerFactory.creer(rapport)
                .simuler(agenceService.findById(id), jours, offre);   // la simulation a besoin de l'entité
    }

    @Operation(summary = "Mettre à jour une agence et lui ajouter des employés")
    @ApiResponse(responseCode = "200", description = "Agence mise à jour avec ses employés")
    @ApiResponse(responseCode = "400", description = "Liste vide ou données invalides")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @PostMapping("/{id}/employes")
    public AgenceDTO ajouterEmployes(@PathVariable Long id,
                                     @RequestBody @Valid AgenceEmployesRequest request) {
        return agenceMapper.toDTO(
                agenceService.ajouterEmployes(id,
                        agenceMapper.fromDTO(request.agence()),
                        employeMapper.fromDTOList(request.employes())));
    }
    @PostMapping("/findbynom")
    public AgenceDTO findByNom(@RequestParam String nom) {
        return agenceMapper.toDTO(agenceService.findByNom(nom));
    }
    @GetMapping("/recherche")
    public List<AgenceDTO> findByAdresse(@RequestParam String adresse) {
        return agenceMapper.toDTOList(agenceService.findByAdresseContaining(adresse));
    }
}