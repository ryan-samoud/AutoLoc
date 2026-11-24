package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AgenceEmployesRequest(
        @NotNull(message = "agence est obligatoire") @Valid AgenceDTO agence,
        @NotEmpty(message = "employes ne doit pas être vide") @Valid List<EmployeDTO> employes) {}
