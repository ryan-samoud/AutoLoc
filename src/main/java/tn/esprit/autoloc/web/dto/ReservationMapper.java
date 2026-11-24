package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "vehicule.idVehicule", target = "vehiculeId")
    @Mapping(source = "client.idClient", target = "clientId")
    @Mapping(source = "contrat.idContrat", target = "contratId")
    ReservationDTO toDTO(Reservation reservation);

    @Mapping(source = "vehiculeId", target = "vehicule")
    @Mapping(source = "clientId", target = "client")
    @Mapping(source = "contratId", target = "contrat")
    Reservation fromDTO(ReservationDTO reservationDTO);

    List<ReservationDTO> toDTOList(List<Reservation> reservations);

    List<Reservation> fromDTOList(List<ReservationDTO> reservationDTOs);

    default Vehicule vehiculeFromId(Long id) {
        if (id == null) return null;
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        return v;
    }

    default Client clientFromId(Long id) {
        if (id == null) return null;
        Client c = new Client();
        c.setIdClient(id);
        return c;
    }

    default Contrat contratFromId(Long id) {
        if (id == null) return null;
        Contrat c = new Contrat();
        c.setIdContrat(id);
        return c;
    }
}
