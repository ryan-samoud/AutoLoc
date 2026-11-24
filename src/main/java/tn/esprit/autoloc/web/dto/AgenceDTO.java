package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idAgence;

    @NotBlank(message = "nom est obligatoire")
    @Size(max = 100, message = "nom: 100 caractères maximum")
    private String nom;

    @NotBlank(message = "ville est obligatoire")
    @Size(max = 50, message = "ville: 50 caractères maximum")
    private String ville;

    @NotBlank(message = "adresse est obligatoire")
    @Size(max = 150, message = "adresse: 150 caractères maximum")
    private String adresse;

    @NotBlank(message = "telephone est obligatoire")
    @Size(max = 20, message = "telephone: 20 caractères maximum")
    private String telephone;
}
