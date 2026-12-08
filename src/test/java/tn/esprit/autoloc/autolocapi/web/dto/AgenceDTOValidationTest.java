package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.autolocapi.domain.RoleEmploye;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AgenceDTOValidationTest {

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

    private AgenceDTO valid() {
        AgenceDTO dto = new AgenceDTO();
        dto.setNom("Agence Centre");
        dto.setVille("Tunis");
        dto.setAdresse("Avenue Habib Bourguiba");
        dto.setTelephone("71123456");
        dto.setEffectif(5);
        return dto;
    }

    private boolean hasViolationOn(Set<ConstraintViolation<AgenceDTO>> violations, String field) {
        return violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals(field));
    }

    @Test
    void validAgenceHasNoViolation() {
        assertTrue(validator.validate(valid()).isEmpty());
    }

    @Test
    void blankNomAndVilleAreRejected() {
        AgenceDTO dto = valid();
        dto.setNom("");
        dto.setVille(null);
        Set<ConstraintViolation<AgenceDTO>> violations = validator.validate(dto);
        assertTrue(hasViolationOn(violations, "nom"));
        assertTrue(hasViolationOn(violations, "ville"));
    }

    @Test
    void invalidTelephoneIsRejected() {
        AgenceDTO dto = valid();
        dto.setTelephone("12ab");
        assertTrue(hasViolationOn(validator.validate(dto), "telephone"));
    }

    @Test
    void negativeEffectifIsRejected() {
        AgenceDTO dto = valid();
        dto.setEffectif(-3);
        assertTrue(hasViolationOn(validator.validate(dto), "effectif"));
    }

    @Test
    void nestedEmployeIsValidated() {
        AgenceDTO dto = valid();
        dto.setEmployes(List.of(new EmployeDTO(null, "", "Ali", RoleEmploye.AGENT)));
        assertTrue(hasViolationOn(validator.validate(dto), "employes[0].nom"));
    }
}
