package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AgenceServiceImplTest extends AbstractGenericServiceTest<Agence> {

    private IAgenceRepository agenceRepository;
    private VehiculeServiceImpl vehiculeService;
    private IEmployeService employeService;
    private AgenceServiceImpl agenceService;

    @BeforeEach
    void setUp() {
        agenceRepository = mock(IAgenceRepository.class);
        vehiculeService = mock(VehiculeServiceImpl.class);
        employeService = mock(IEmployeService.class);
        agenceService = new AgenceServiceImpl(agenceRepository, vehiculeService, employeService);
        repository = agenceRepository;
        service = agenceService;
    }

    @Override
    protected Agence newEntity() {
        return Agence.builder().nom("Agence Ariana").ville("Tunis").adresse("1 Rue Hedi").telephone("71585874").build();
    }

    @Override
    protected void setId(Agence entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Agence invalidEntity() {
        return Agence.builder().nom("").ville("Tunis").build();
    }

    @Test
    void hasVehiculesReturnsTrueWhenNotEmpty() {
        Agence agence = newEntity();
        agence.setVehicules(Set.of(new Vehicule()));
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertTrue(agenceService.hasVehicules(1L));
    }

    @Test
    void hasVehiculesReturnsFalseWhenEmpty() {
        Agence agence = newEntity();
        agence.setVehicules(Set.of());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertFalse(agenceService.hasVehicules(1L));
    }

    @Test
    void updateAvecEmployesCreatesEmployesAndSetsEffectif() {
        Agence existing = newEntity();
        setId(existing, 1L);
        Agence incoming = newEntity();
        Employe e1 = Employe.builder().nom("A").prenom("B").build();
        Employe e2 = Employe.builder().nom("C").prenom("D").build();
        incoming.setEmployes(new ArrayList<>(List.of(e1, e2)));

        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(any(Agence.class))).thenAnswer(inv -> inv.getArgument(0));
        when(employeService.create(any(Employe.class))).thenAnswer(inv -> inv.getArgument(0));

        Agence result = agenceService.updateAvecEmployes(1L, incoming);

        assertEquals(2, result.getEffectif());
        assertEquals(2, result.getEmployes().size());
        assertSame(existing, e1.getAgence());
        verify(employeService, times(2)).create(any(Employe.class));
    }

    @Test
    void simulerBuildsReportWithTotal() {
        Agence agence = newEntity();
        setId(agence, 1L);
        Vehicule v = new Vehicule();
        agence.setVehicules(Set.of(v));
        when(vehiculeService.calculTarif(v, 3, VehiculeOffre.STANDARD)).thenReturn(300.0);

        String rapport = agenceService.simuler(agence, 3, VehiculeOffre.STANDARD);

        assertTrue(rapport.contains("Agence Ariana"));
        assertTrue(rapport.contains("Total 300.0"));
    }
}
