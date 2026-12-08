package tn.esprit.autoloc.autolocapi.web.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.web.dto.EmployeDTO;

import java.util.List;

@Mapper(componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface EmployeMapper {

    EmployeDTO toDto(Employe employe);

    List<EmployeDTO> toDtoList(List<Employe> employes);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeDTO dto);

    List<Employe> toEntityList(List<EmployeDTO> dtos);
}
