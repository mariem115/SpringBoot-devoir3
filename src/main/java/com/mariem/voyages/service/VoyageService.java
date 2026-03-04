package com.mariem.voyages.service;

import java.util.List;

import org.springframework.data.domain.Page;
import com.mariem.voyages.entities.Circuit;
import com.mariem.voyages.entities.Voyage;

public interface VoyageService {
	Voyage saveVoyage(Voyage v);
	Voyage updateVoyage(Voyage v);
	void deleteVoyage(Voyage v);
	void deleteVoyageById(Long id);
	Voyage getVoyage(Long id);
	List<Voyage> getAllVoyages();
	List<Voyage> findByDestination(String destination);
	List<Voyage> findByDestinationContains(String destination);
	List<Voyage> findByDestinationPrix (String destination, Double prix);
	List<Voyage> findByCircuit (Circuit circuit);
	List<Voyage> findByCircuitIdCir(Long id);
	List<Voyage> findByOrderByDestinationAsc();
	List<Voyage> trierVoyagesDestinationPrix();

	
	Page<Voyage> getAllVoyagesParPage(int page, int size);
	
	List<Circuit> getAllCircuits();


}
