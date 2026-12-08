package tn.esprit.autoloc.autolocapi.web.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.web.dto.ContratDTO;

import java.util.List;

@Mapper(componentModel = "spring",
        uses = PaiementMapper.class,
        builder = @Builder(disableBuilder = true),
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface ContratMapper {


    ContratDTO toDto(Contrat entity);

    List<ContratDTO> toDtoList(List<Contrat> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratDTO dto);
}
