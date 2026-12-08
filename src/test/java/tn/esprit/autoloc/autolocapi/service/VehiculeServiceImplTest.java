package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.*;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VehiculeServiceImplTest extends AbstractGenericServiceTest<Vehicule> {

    private static final double DELTA = 0.001;

    private IVehiculeRepository vehiculeRepository;
    private IAgenceRepository agenceRepository;
    private IEquipementRepository equipementRepository;
    private VehiculeServiceImpl vehiculeService;

    @BeforeEach
    void setUp() {
        vehiculeRepository = mock(IVehiculeRepository.class);
        agenceRepository = mock(IAgenceRepository.class);
        equipementRepository = mock(IEquipementRepository.class);
        vehiculeService = new VehiculeServiceImpl(vehiculeRepository, agenceRepository, equipementRepository);
        repository = vehiculeRepository;
        service = vehiculeService;
    }

    @Override
    protected Vehicule newEntity() {
        return Vehicule.builder()
                .immatriculation("TN-100-1")
                .marque("Toyota")
                .modele("Yaris")
                .tarifJournalier(new BigDecimal("100"))
                .statut(StatutVehicule.DISPONIBLE)
                .categorie(CategorieVehicule.SUV)
                .build();
    }

    @Override
    protected void setId(Vehicule entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Vehicule invalidEntity() {
        Vehicule v = newEntity();
        v.setImmatriculation(" ");
        return v;
    }

    @Test
    void checkRejectsMissingFields() {
        Vehicule noTarif = newEntity();
        noTarif.setTarifJournalier(null);
        Vehicule noStatut = newEntity();
        noStatut.setStatut(null);
        Vehicule noCategorie = newEntity();
        noCategorie.setCategorie(null);

        assertFalse(vehiculeService.check(noTarif, true));
        assertFalse(vehiculeService.check(noStatut, true));
        assertFalse(vehiculeService.check(noCategorie, true));
    }

    @Test
    void calculTarifStandard() {
        assertEquals(300.0, vehiculeService.calculTarif(newEntity(), 3, VehiculeOffre.STANDARD), DELTA);
    }

    @Test
    void calculTarifWeekendApplies20PercentDiscount() {
        assertEquals(160.0, vehiculeService.calculTarif(newEntity(), 2, VehiculeOffre.WEEKEND), DELTA);
    }

    @Test
    void calculTarifLongueDureeApplies25PercentDiscount() {
        assertEquals(750.0, vehiculeService.calculTarif(newEntity(), 10, VehiculeOffre.LONGUE_DUREE), DELTA);
    }

    @Test
    void calculTarifLongueDureeAddsExtraDiscountAbove2000() {
        // 100 * 0.75 * 30 = 2250 > 2000 -> 2250 * 0.95
        assertEquals(2137.5, vehiculeService.calculTarif(newEntity(), 30, VehiculeOffre.LONGUE_DUREE), DELTA);
    }

    @Test
    void desaffecterRemovesAgence() {
        Vehicule v = newEntity();
        v.setAgence(new Agence());
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule result = vehiculeService.desaffecter(1L);

        assertNull(result.getAgence());
        verify(vehiculeRepository).save(v);
    }

    @Test
    void affecterSetsAgence() {
        Vehicule v = newEntity();
        Agence agence = Agence.builder().nom("Agence A").ville("Tunis").build();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(agence));
        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule result = vehiculeService.affecter(1L, 2L);

        assertSame(agence, result.getAgence());
    }

    @Test
    void affecterThrowsWhenAgenceMissing() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(newEntity()));
        when(agenceRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.affecter(1L, 2L));
    }

    @Test
    void affecterThrowsWhenVehiculeMissing() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.affecter(1L, 2L));
    }

    @Test
    void affecterEquipementAddsEquipement() {
        Vehicule v = newEntity();
        v.setEquipements(new ArrayList<>());
        Equipement gps = Equipement.builder().libelle("GPS").build();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(3L)).thenReturn(Optional.of(gps));
        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule result = vehiculeService.affecterequipement(1L, 3L);

        assertEquals(1, result.getEquipements().size());
        assertSame(gps, result.getEquipements().get(0));
    }

    @Test
    void affecterEquipementThrowsWhenEquipementMissing() {
        Vehicule v = newEntity();
        v.setEquipements(new ArrayList<>());
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(3L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.affecterequipement(1L, 3L));
    }
}
