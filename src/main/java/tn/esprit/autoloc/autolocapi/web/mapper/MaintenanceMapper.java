package tn.esprit.autoloc.autolocapi.web.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.web.dto.MaintenanceDTO;

import java.util.List;

@Mapper(componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface MaintenanceMapper {

    @Mapping(target = "vehiculeId", source = "vehicule.id")
    MaintenanceDTO toDto(Maintenance entity);

    List<MaintenanceDTO> toDtoList(List<Maintenance> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    Maintenance toEntity(MaintenanceDTO dto);
}
