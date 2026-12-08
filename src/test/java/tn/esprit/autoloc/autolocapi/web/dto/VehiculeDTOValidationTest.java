package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VehiculeDTOValidationTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private VehiculeDTO valid() {
        VehiculeDTO dto = new VehiculeDTO();
        dto.setImmatriculation("123 TUN 4567");
        dto.setMarque("Renault");
        dto.setModele("Clio");
        dto.setAnnee(2022);
        dto.setKilometrage(15000);
        dto.setTarifJournalier(new BigDecimal("89.90"));
        dto.setStatut(StatutVehicule.DISPONIBLE);
        dto.setCategorie(CategorieVehicule.CITADINE);
        return dto;
    }

    private boolean hasViolationOn(Set<ConstraintViolation<VehiculeDTO>> violations, String field) {
        return violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals(field));
    }

    @Test
    void validVehiculeHasNoViolation() {
        assertTrue(validator.validate(valid()).isEmpty());
    }

    @Test
    void blankImmatriculationIsRejectedWithMessage() {
        VehiculeDTO dto = valid();
        dto.setImmatriculation("  ");
        Set<ConstraintViolation<VehiculeDTO>> violations = validator.validate(dto);
        assertTrue(hasViolationOn(violations, "immatriculation"));
        assertTrue(violations.stream()
                .anyMatch(v -> "L'immatriculation est obligatoire".equals(v.getMessage())));
    }

    @Test
    void immatriculationWithForbiddenCharactersIsRejected() {
        VehiculeDTO dto = valid();
        dto.setImmatriculation("12#3");
        assertTrue(hasViolationOn(validator.validate(dto), "immatriculation"));
    }

    @Test
    void missingMarqueAndModeleAreRejected() {
        VehiculeDTO dto = valid();
        dto.setMarque(null);
        dto.setModele("");
        Set<ConstraintViolation<VehiculeDTO>> violations = validator.validate(dto);
        assertTrue(hasViolationOn(violations, "marque"));
        assertTrue(hasViolationOn(violations, "modele"));
    }

    @Test
    void nonPositiveTarifIsRejected() {
        VehiculeDTO dto = valid();
        dto.setTarifJournalier(BigDecimal.ZERO);
        assertTrue(hasViolationOn(validator.validate(dto), "tarifJournalier"));
    }

    @Test
    void tarifWithTooManyDecimalsIsRejected() {
        VehiculeDTO dto = valid();
        dto.setTarifJournalier(new BigDecimal("10.123"));
        assertTrue(hasViolationOn(validator.validate(dto), "tarifJournalier"));
    }

    @Test
    void negativeKilometrageAndOldYearAreRejected() {
        VehiculeDTO dto = valid();
        dto.setKilometrage(-1);
        dto.setAnnee(1980);
        Set<ConstraintViolation<VehiculeDTO>> violations = validator.validate(dto);
        assertTrue(hasViolationOn(violations, "kilometrage"));
        assertTrue(hasViolationOn(violations, "annee"));
    }

    @Test
    void missingStatutAndCategorieAreRejected() {
        VehiculeDTO dto = valid();
        dto.setStatut(null);
        dto.setCategorie(null);
        assertEquals(2, validator.validate(dto).size());
    }
}
