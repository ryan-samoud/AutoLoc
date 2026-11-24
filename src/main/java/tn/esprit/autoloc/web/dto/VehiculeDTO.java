package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idVehicule;

    @NotBlank(message = "immatriculation est obligatoire")
    @Size(max = 20, message = "immatriculation: 20 caractères maximum")
    private String immatriculation;

    @NotBlank(message = "marque est obligatoire")
    @Size(max = 50, message = "marque: 50 caractères maximum")
    private String marque;

    @NotBlank(message = "modele est obligatoire")
    @Size(max = 50, message = "modele: 50 caractères maximum")
    private String modele;

    @NotNull(message = "categorie est obligatoire")
    private CategorieVehicule categorie;

    @NotNull(message = "tarifJournalier est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "tarifJournalier doit être positif")
    private BigDecimal tarifJournalier;

    @NotNull(message = "statut est obligatoire")
    private StatutVehicule statut;
}