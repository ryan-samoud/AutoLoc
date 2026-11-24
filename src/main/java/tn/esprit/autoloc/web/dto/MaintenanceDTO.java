package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idMaintenance;

    @NotNull(message = "dateDebut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;   // optionnel (maintenance en cours)

    @Size(max = 255, message = "description: 255 caractères maximum")
    private String description;

    @NotNull(message = "vehiculeId est obligatoire")
    private Long vehiculeId;

    @JsonIgnore
    @AssertTrue(message = "dateFin doit être postérieure ou égale à dateDebut")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
