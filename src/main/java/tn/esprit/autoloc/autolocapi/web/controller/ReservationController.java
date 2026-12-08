package tn.esprit.autoloc.autolocapi.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.service.IClientService;
import tn.esprit.autoloc.autolocapi.service.IReservationService;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.dto.ReservationDTO;
import tn.esprit.autoloc.autolocapi.web.mapper.ReservationMapper;

import java.util.List;

@RestController
@RequestMapping("reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;
    private final IClientService clientService;
    private final IVehiculeService vehiculeService;
    private final ReservationMapper reservationMapper;

    @GetMapping
    public List<ReservationDTO> findAll() {
        return reservationMapper.toDtoList(reservationService.findAll());
    }

    @GetMapping("{id}")
    public ReservationDTO findById(@PathVariable Long id) {
        return reservationMapper.toDto(reservationService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO create(@Valid @RequestBody ReservationDTO dto) {
        return reservationMapper.toDto(reservationService.create(toEntity(dto)));
    }

    @PutMapping("{id}")
    public ReservationDTO update(@PathVariable Long id, @Valid @RequestBody ReservationDTO dto) {
        Reservation existing = reservationService.findById(id);
        Reservation entity = toEntity(dto);
        entity.setContrat(existing.getContrat());
        return reservationMapper.toDto(reservationService.update(id, entity));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }

    /** Convertit le DTO et résout le client et le véhicule (404 si l'identifiant n'existe pas). */
    private Reservation toEntity(ReservationDTO dto) {
        Reservation reservation = reservationMapper.toEntity(dto);
        reservation.setClient(clientService.findById(dto.getClientId()));
        reservation.setVehicule(vehiculeService.findById(dto.getVehiculeId()));
        return reservation;
    }
}
