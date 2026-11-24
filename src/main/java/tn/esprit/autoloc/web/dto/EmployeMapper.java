package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(source = "agence.idAgence", target = "agenceId")
    EmployeDTO toDTO(Employe employe);

    @Mapping(source = "agenceId", target = "agence")
    Employe fromDTO(EmployeDTO employeDTO);

    List<EmployeDTO> toDTOList(List<Employe> employes);

    List<Employe> fromDTOList(List<EmployeDTO> employeDTOs);

    default Agence agenceFromId(Long id) {
        if (id == null) return null;
        Agence a = new Agence();
        a.setIdAgence(id);
        return a;
    }
}
