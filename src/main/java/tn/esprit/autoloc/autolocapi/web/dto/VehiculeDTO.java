package tn.esprit.autoloc.autolocapi.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "L'immatriculation est obligatoire")
    @Size(min = 3, max = 20, message = "L'immatriculation doit contenir entre 3 et 20 caractères")
    @Pattern(regexp = "^[A-Za-z0-9 -]*$",
            message = "L'immatriculation ne peut contenir que des lettres, chiffres, espaces et tirets")
    private String immatriculation;

    @NotBlank(message = "La marque est obligatoire")
    @Size(max = 50, message = "La marque ne doit pas dépasser 50 caractères")
    private String marque;

    @NotBlank(message = "Le modèle est obligatoire")
    @Size(max = 50, message = "Le modèle ne doit pas dépasser 50 caractères")
    private String modele;

    @Min(value = 1990, message = "L'année doit être supérieure ou égale à 1990")
    @Max(value = 2100, message = "L'année doit être inférieure ou égale à 2100")
    private Integer annee;

    @Size(max = 30, message = "La couleur ne doit pas dépasser 30 caractères")
    private String couleur;

    @PositiveOrZero(message = "Le kilométrage ne peut pas être négatif")
    private Integer kilometrage;

    @NotNull(message = "Le tarif journalier est obligatoire")
    @Positive(message = "Le tarif journalier doit être strictement positif")
    @Digits(integer = 8, fraction = 2, message = "Le tarif journalier doit avoir au plus 8 chiffres et 2 décimales")
    private BigDecimal tarifJournalier;

    @NotNull(message = "Le statut est obligatoire")
    private StatutVehicule statut;

    @NotNull(message = "La catégorie est obligatoire")
    private CategorieVehicule categorie;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long agenceId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private List<EquipementDTO> equipements;
}
