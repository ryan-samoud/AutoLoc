package tn.esprit.autoloc.autolocapi.web.dto;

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
public class PaiementDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotNull(message = "Le montant est obligatoire")
    @Positive(message = "Le montant doit être strictement positif")
    @Digits(integer = 8, fraction = 2, message = "Le montant doit avoir au plus 8 chiffres et 2 décimales")
    private BigDecimal montant;

    @NotNull(message = "La date de paiement est obligatoire")
    @PastOrPresent(message = "La date de paiement ne peut pas être dans le futur")
    private LocalDate datePaiement;

    @NotBlank(message = "Le mode de paiement est obligatoire")
    @Size(max = 30, message = "Le mode de paiement ne doit pas dépasser 30 caractères")
    private String modePaiement;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long contratId;
}
