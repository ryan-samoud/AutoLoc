package tn.esprit.autoloc.autolocapi.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.repository.AgenceVehiculesDTO;
import tn.esprit.autoloc.autolocapi.service.IAgenceRecherche;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;
import tn.esprit.autoloc.autolocapi.service.IAgenceSimulation;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.web.mapper.AgenceMapper;

import java.util.List;

@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceSimulation simulation;
    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;
    private final IAgenceRecherche recherche;

    @GetMapping
    public List<AgenceDTO> findAll() {
        return agenceMapper.toDtoList(agenceService.findAll());
    }

    @GetMapping("{id}")
    public AgenceDTO findById(@PathVariable Long id) {
        return agenceMapper.toDto(agenceService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDto(agenceService.create(agenceMapper.toEntity(agence)));
    }

    @PutMapping("{id}")
    public AgenceDTO update(@PathVariable Long id, @Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDto(agenceService.update(id, agenceMapper.toEntity(agence)));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @GetMapping("{id}/simulation")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulation.simuler(agenceService.findById(id), jours, offre);
    }

    @PutMapping("{id}/employes")
    public AgenceDTO updateAvecEmployes(@PathVariable Long id, @Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDto(agenceService.updateAvecEmployes(id, agenceMapper.toEntity(agence)));
    }

    @GetMapping("recherche")
    public AgenceDTO findByNom(@RequestParam String nom) {
        return agenceMapper.toDto(recherche.findByNom(nom));
    }

    @GetMapping("adresse")
    public List<AgenceDTO> findByAdresse(@RequestParam String partie) {
        return agenceMapper.toDtoList(recherche.findByAdresse(partie));
    }

    @GetMapping("nombre-vehicules")
    public List<AgenceVehiculesDTO> findAgencesAvecNombreVehicules() {
        return recherche.findAgencesAvecNombreVehicules();
    }
}
