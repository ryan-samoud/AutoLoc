package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EquipementDTOValidationTest {

    @Test
    void libelleIsMandatory() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();

            assertTrue(validator.validate(new EquipementDTO(null, "GPS")).isEmpty());

            var violations = validator.validate(new EquipementDTO(null, " "));
            assertEquals(1, violations.size());
            assertEquals("Le libellé de l'équipement est obligatoire",
                    violations.iterator().next().getMessage());
        }
    }
}
