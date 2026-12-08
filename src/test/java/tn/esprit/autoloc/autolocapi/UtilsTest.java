package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UtilsTest {

    @Test
    void isNotEmptyRejectsNullEmptyAndBlank() {
        assertFalse(Utils.isNotEmpty(null));
        assertFalse(Utils.isNotEmpty(""));
        assertFalse(Utils.isNotEmpty("   "));
    }

    @Test
    void isNotEmptyAcceptsText() {
        assertTrue(Utils.isNotEmpty("abc"));
    }
}
