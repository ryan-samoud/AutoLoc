package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    @Query("""
            select new tn.esprit.autoloc.autolocapi.repository.AgenceVehiculesDTO(a.id, a.nom, count(v))
            from Agence a left join a.vehicules v
            group by a.id, a.nom
            """)
    List<AgenceVehiculesDTO> findAgencesAvecNombreVehicules();
}
