package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    @Query("""
        select new tn.esprit.autoloc.autolocapi.repository.AgenceVehiculesDTO(
            a.id, a.nom, count(distinct v), a.effectif, count(distinct e))
        from Agence a
        left join a.vehicules v
        left join a.employes e
        group by a.id, a.nom, a.effectif
        """)
    List<AgenceVehiculesDTO> findAgencesAvecNombreVehicules();

}
