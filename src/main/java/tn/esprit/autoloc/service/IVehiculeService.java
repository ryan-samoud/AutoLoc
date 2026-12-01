package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int nbjours, VehiculeOffre offre);
    Vehicule desaffecter(Long id);
    Vehicule affecter(Long id,Long idAgence);
    Vehicule affecterequipement(Long id,Long idEquipement);
    List<Vehicule> findByTarifMin(BigDecimal tarifMin);
}
