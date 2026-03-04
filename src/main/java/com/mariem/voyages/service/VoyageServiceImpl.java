package com.mariem.voyages.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.mariem.voyages.entities.Circuit;
import com.mariem.voyages.entities.Voyage;
import com.mariem.voyages.repos.CircuitRepository;
import com.mariem.voyages.repos.VoyageRepository;
import com.mariem.voyages.repos.CircuitRepository;

@Service
public class VoyageServiceImpl implements VoyageService {
	
	@Autowired
	VoyageRepository voyageRepository;
	
	@Autowired
	CircuitRepository circuitRepository;

	@Override
	public Voyage saveVoyage(Voyage v) {
		return voyageRepository.save(v);
	}

	@Override
	public Voyage updateVoyage(Voyage v) {
		return voyageRepository.save(v);
	}

	@Override
	public void deleteVoyage(Voyage v) {
		voyageRepository.delete(v);
		
	}

	@Override
	public void deleteVoyageById(Long id) {
		voyageRepository.deleteById(id);
	}

	@Override
	public Voyage getVoyage(Long id) {
		return voyageRepository.findById(id).get();
	}

	@Override
	public List<Voyage> getAllVoyages() {
		return voyageRepository.findAll();
	}

	@Override
	public Page<Voyage> getAllVoyagesParPage(int page, int size) {
		return voyageRepository.findAll(PageRequest.of(page, size));	
	}

	@Override
	public List<Voyage> findByDestination(String destination) {
		return voyageRepository.findByDestination(destination) ;
	}

	@Override
	public List<Voyage> findByDestinationContains(String destination) {
		return voyageRepository.findByDestinationContains(destination);
	}

	@Override
	public List<Voyage> findByDestinationPrix(String destination, Double prix) {
		return null;
	}

	@Override
	public List<Voyage> findByCircuit(Circuit circuit) {
		return voyageRepository.findByCircuit(circuit);
	}

	@Override
	public List<Voyage> findByCircuitIdCir(Long id) {
		return voyageRepository.findByCircuitIdCir(id);
	}

	@Override
	public List<Voyage> findByOrderByDestinationAsc() {
		return voyageRepository.findByOrderByDestinationAsc();
	}

	@Override
	public List<Voyage> trierVoyagesDestinationPrix() {
		return voyageRepository.trierVoyagesDestinationsPrix();
	}

	@Override
	public List<Circuit> getAllCircuits() {
		return circuitRepository.findAll();

	}
	

}
