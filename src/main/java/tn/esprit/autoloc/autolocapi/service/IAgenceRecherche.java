package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.repository.AgenceVehiculesDTO;

import java.util.List;

public interface IAgenceRecherche {
    Agence findByNom(String nom);
    List<Agence> findByAdresse(String adresse);
    List<AgenceVehiculesDTO> findAgencesAvecNombreVehicules();
}
