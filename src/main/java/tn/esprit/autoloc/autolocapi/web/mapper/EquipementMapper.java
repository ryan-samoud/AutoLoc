package tn.esprit.autoloc.autolocapi.web.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.web.dto.EquipementDTO;

import java.util.List;

@Mapper(componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface EquipementMapper {

    EquipementDTO toDto(Equipement equipement);

    List<EquipementDTO> toDtoList(List<Equipement> equipements);

    @Mapping(target = "id", ignore = true)
    Equipement toEntity(EquipementDTO dto);
}
