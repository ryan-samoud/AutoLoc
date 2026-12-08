package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final IVehiculeRepository vehiculeRepository;

    public VehiculeServiceImpl(IVehiculeRepository repository,
                               IAgenceRepository agenceRepository,
                               IEquipementRepository equipementRepository) {
        super(repository);
        this.vehiculeRepository = repository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    @Override
    public boolean check(Vehicule v, boolean isNew) {
        return v != null
                && Utils.isNotEmpty(v.getImmatriculation())
                && Utils.isNotEmpty(v.getMarque())
                && Utils.isNotEmpty(v.getModele())
                && v.getTarifJournalier() != null
                && v.getStatut() != null
                && v.getCategorie() != null;
    }

    @Override
    protected String getEntityName() { return "Vehicule"; }

    @Override
    protected Long getId(Vehicule v) { return v.getId(); }

    @Override
    protected void setFields(Vehicule source, Vehicule target) {
        target.setImmatriculation(source.getImmatriculation());
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setAnnee(source.getAnnee());
        target.setCouleur(source.getCouleur());
        target.setKilometrage(source.getKilometrage());
        target.setTarifJournalier(source.getTarifJournalier());
        target.setStatut(source.getStatut());
        target.setCategorie(source.getCategorie());
    }

    public double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre) {
        double tarifJour = vehicule.getTarifJournalier().doubleValue();
        double total;

        if (offre == VehiculeOffre.WEEKEND) {
            total = tarifJour * 0.80 * jours;
        } else if (offre == VehiculeOffre.LONGUE_DUREE) {
            total = tarifJour * 0.75 * jours;
            if (total > 2000) {
                total = total * 0.95;
            }
        } else {
            total = tarifJour * jours;
        }
        return total;
    }

    @Override
    public Vehicule desaffecter(Long id) {
        var vehicule = findById(id);
        vehicule.setAgence(null);
        return repository.save(vehicule);
    }

    @Override
    public Vehicule affecter(Long id, Long idAgence) {
        var vehicule = findById(id);
        var agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("agence", idAgence.toString()));
        vehicule.setAgence(agence);
        return repository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterequipement(Long id, Long idEquipement) {
        var vehicule = findById(id);
        var equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("equipement", idEquipement.toString()));
        vehicule.getEquipements().add(equipement);
        return repository.save(vehicule);
    }

    @Override
    public List<Vehicule> findByTarifMinimum(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarif);
    }

    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return vehiculeRepository.findByImmatriculation(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException(getEntityName(), "immatriculation", immatriculation));
    }

    @Override
    public List<Vehicule> findByEffectifAgence(Integer effectif) {
        return vehiculeRepository.findByEffectifAgence(effectif);
    }

    @Override
    public List<String> findMarques() {
        return vehiculeRepository.findMarques();
    }

    @Override
    public List<Vehicule> findTarifSuperieurMoyenne() {
        return vehiculeRepository.findTarifSuperieurMoyenne();
    }

    @Override
    public Vehicule ajouterParDefaut() {
        String date = LocalDateTime.now(ZoneId.systemDefault())
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return create(Vehicule.builder()
                .immatriculation("VH-" + date)
                .marque("Marque")
                .modele("Modele")
                .tarifJournalier(BigDecimal.valueOf(100))
                .statut(StatutVehicule.DISPONIBLE)
                .categorie(CategorieVehicule.CITADINE)
                .build());
    }
}
