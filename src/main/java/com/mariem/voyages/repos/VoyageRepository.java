package com.mariem.voyages.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mariem.voyages.entities.Circuit;
import com.mariem.voyages.entities.Voyage;

public interface VoyageRepository extends JpaRepository<Voyage, Long> {
	List <Voyage> findByDestination(String destination);
	List <Voyage> findByDestinationContains(String destination);
	
	/*@Query("select v from Voyage v where v.destination like %?1 and v.prix > ?2")
	List<Voyage> findByDestinationPrix (String destination, Double prix);*/
	
	@Query("select v from Voyage v where v.destination like %:destination and v.prix > :prix")
	List<Voyage> findByDestinationPrix (@Param("destination") String destination,@Param("prix") Double prix);
	
	@Query("select v from Voyage v where v.circuit = ?1")
	List<Voyage> findByCircuit (Circuit circuit);
	
	List<Voyage> findByCircuitIdCir(Long id);
	
	List<Voyage> findByOrderByDestinationAsc();
	
	@Query("select v from Voyage v order by v.destination ASC, v.prix DESC")
	List<Voyage> trierVoyagesDestinationsPrix ();

	
}
