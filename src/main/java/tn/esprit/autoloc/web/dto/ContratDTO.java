package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idContrat;

    @NotNull(message = "dateSignature est obligatoire")
    private LocalDate dateSignature;

    @NotNull(message = "montantTotal est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "montantTotal doit être positif")
    @Digits(integer = 8, fraction = 2, message = "montantTotal: 8 chiffres et 2 décimales maximum")
    private BigDecimal montantTotal;

    private boolean valide;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long reservationId;   // lecture seule
}
