package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Contrat;

import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    @Query("select c from Contrat c where year(c.dateSignature) = year(current_date)")
    List<Contrat> findContratsAnneeEnCours();
}
