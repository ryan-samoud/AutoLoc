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
public class EquipementDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idEquipement;

    @NotBlank(message = "libelle est obligatoire")
    @Size(max = 50, message = "libelle: 50 caractères maximum")
    private String libelle;
}
