package tn.esprit.autoloc.autolocapi.service;

import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.MultipleChoicesException;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.io.AgenceReporterFactory;
import tn.esprit.autoloc.autolocapi.io.IAgenceReporter;
import tn.esprit.autoloc.autolocapi.io.ReportBehavior;
import tn.esprit.autoloc.autolocapi.io.ReportType;
import tn.esprit.autoloc.autolocapi.repository.AgenceVehiculesDTO;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;

import java.util.ArrayList;
import java.util.List;

@Primary
@Service
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long>
        implements IAgenceService, IAgenceSimulation, IAgenceRecherche {

    private final VehiculeServiceImpl vehiculeServiceImpl;
    private final IEmployeService employeService;
    private final IAgenceRepository agenceRepository;

    public AgenceServiceImpl(IAgenceRepository repository,
                             VehiculeServiceImpl vehiculeServiceImpl,
                             IEmployeService employeService) {
        super(repository);
        this.agenceRepository = repository;
        this.vehiculeServiceImpl = vehiculeServiceImpl;
        this.employeService = employeService;
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return agence != null
                && Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getVille());
    }
    @Transactional
    @Override
    public boolean hasVehicules(Long id) {
        return !findById(id).getVehicules().isEmpty();
    }

    @Override
    protected String getEntityName() { return "Agence"; }

    @Override
    protected Long getId(Agence agence) { return agence.getId(); }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setVille(source.getVille());
        target.setAdresse(source.getAdresse());
        target.setTelephone(source.getTelephone());
    }

    @Override
    @Transactional
    public Agence updateAvecEmployes(Long id, Agence agence) {
        Agence updated = update(id, agence);
        List<Employe> inserted = new ArrayList<>();
        for (Employe e : agence.getEmployes()) {
            updated.addEmploye(e);
            inserted.add(employeService.create(e));
        }
        updated.setEffectif(inserted.size());
        return repository.save(updated);
    }

    @Override
    @ReportBehavior(type = ReportType.LOGGER)
    @Scheduled(fixedRate = 15000)
    public void checkEffectif() {
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);
        reporter.putHeader("La vérification de l'effectif est en cours...");

        for (AgenceVehiculesDTO a : agenceRepository.findAgencesAvecNombreVehicules()) {
            long declare = a.effectif() == null ? 0 : a.effectif();
            if (declare != a.nbEmployes()) {
                reporter.putEffectif("Incohérence agence " + a.id() + " (" + a.nom()
                        + ") : effectif déclaré = " + declare
                        + ", employés réels = " + a.nbEmployes());
            }
        }
    }

    @Override
    @ReportBehavior(type = ReportType.HYBRID)
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        StringBuilder rapport = new StringBuilder();
        rapport.append("Id: " + agence.getId() + ", Nom :" + agence.getNom() + "Tel : " + agence.getTelephone() + "\n");
        double total = 0;
        for (Vehicule vehicule : agence.getVehicules()) {
            total += vehiculeServiceImpl.calculTarif(vehicule, nbJours, offre);
        }
        rapport.append(" Total " + total);
        return rapport.toString();
    }

    @Override
    public Agence findByNom(String nom) {
        List<Agence> agences = agenceRepository.findByNom(nom);
        if (agences.isEmpty()) {
            throw new ResourceNotFoundException(getEntityName(), "nom", nom);
        }
        if (agences.size() > 1) {
            throw new MultipleChoicesException(getEntityName(), "nom", nom);
        }
        return agences.get(0);
    }

    @Override
    public List<Agence> findByAdresse(String adresse) {
        return agenceRepository.findByAdresseContaining(adresse);
    }

    @Override
    public List<AgenceVehiculesDTO> findAgencesAvecNombreVehicules() {
        return agenceRepository.findAgencesAvecNombreVehicules();
    }
}
