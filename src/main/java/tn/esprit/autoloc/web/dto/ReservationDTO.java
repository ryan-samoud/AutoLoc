package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

import tn.esprit.autoloc.domain.StatutReservation;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idReservation;

    @NotNull(message = "dateDebut est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "dateFin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "statut est obligatoire")
    private StatutReservation statut;

    @NotNull(message = "vehiculeId est obligatoire")
    private Long vehiculeId;

    @NotNull(message = "clientId est obligatoire")
    private Long clientId;

    private Long contratId;   // optionnel (contrat créé après la réservation)

    @JsonIgnore
    @AssertTrue(message = "dateFin doit être postérieure ou égale à dateDebut")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
