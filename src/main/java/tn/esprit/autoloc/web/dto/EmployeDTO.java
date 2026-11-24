package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import tn.esprit.autoloc.domain.RoleEmploye;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idEmploye;

    @NotBlank(message = "nom est obligatoire")
    @Size(max = 50, message = "nom: 50 caractères maximum")
    private String nom;

    @NotBlank(message = "prenom est obligatoire")
    @Size(max = 50, message = "prenom: 50 caractères maximum")
    private String prenom;

    @NotNull(message = "role est obligatoire")
    private RoleEmploye role;

    private Long agenceId;   // optionnel
}
