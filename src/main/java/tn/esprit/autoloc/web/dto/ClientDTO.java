package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class ClientDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idClient;

    @NotBlank(message = "nom est obligatoire")
    @Size(max = 50, message = "nom: 50 caractères maximum")
    private String nom;

    @NotBlank(message = "prenom est obligatoire")
    @Size(max = 50, message = "prenom: 50 caractères maximum")
    private String prenom;

    @NotBlank(message = "email est obligatoire")
    @Email(message = "email invalide")
    @Size(max = 100, message = "email: 100 caractères maximum")
    private String email;

    @NotBlank(message = "telephone est obligatoire")
    @Size(max = 20, message = "telephone: 20 caractères maximum")
    private String telephone;

    @NotBlank(message = "numPermis est obligatoire")
    @Size(max = 30, message = "numPermis: 30 caractères maximum")
    private String numPermis;

    @NotNull(message = "dateInscription est obligatoire")
    @PastOrPresent(message = "dateInscription ne peut pas être dans le futur")
    private LocalDate dateInscription;
}
