package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int nbjours, VehiculeOffre offre);
    Vehicule desaffecter(Long id);
    Vehicule affecter(Long id,Long idAgence);
    Vehicule affecterequipement(Long id, Long idEquipement);

    List<Vehicule> findByTarifMinimum(BigDecimal tarif);
    Vehicule findByImmatriculation(String immatriculation);
    List<Vehicule> findByEffectifAgence(Integer effectif);
    List<String> findMarques();
    List<Vehicule> findTarifSuperieurMoyenne();
    Vehicule ajouterParDefaut();
}
