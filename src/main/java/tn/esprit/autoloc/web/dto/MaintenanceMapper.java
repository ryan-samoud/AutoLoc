package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(source = "vehicule.idVehicule", target = "vehiculeId")
    MaintenanceDTO toDTO(Maintenance maintenance);

    @Mapping(source = "vehiculeId", target = "vehicule")
    Maintenance fromDTO(MaintenanceDTO maintenanceDTO);

    List<MaintenanceDTO> toDTOList(List<Maintenance> maintenances);

    List<Maintenance> fromDTOList(List<MaintenanceDTO> maintenanceDTOs);

    default Vehicule vehiculeFromId(Long id) {
        if (id == null) return null;
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        return v;
    }
}
