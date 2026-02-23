package com.mariem.voyages.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.mariem.voyages.entities.Voyage;
import com.mariem.voyages.repos.VoyageRepository;

@Service
public class VoyageServiceImpl implements VoyageService {
	
	@Autowired
	VoyageRepository voyageRepository;

	@Override
	public Voyage saveVoyage(Voyage v) {
		// TODO Auto-generated method stub
		return voyageRepository.save(v);
	}

	@Override
	public Voyage updateVoyage(Voyage v) {
		// TODO Auto-generated method stub
		return voyageRepository.save(v);
	}

	@Override
	public void deleteVoyage(Voyage v) {
		voyageRepository.delete(v);
		
	}

	@Override
	public void deleteVoyageById(Long id) {
		// TODO Auto-generated method stub
		voyageRepository.deleteById(id);
	}

	@Override
	public Voyage getVoyage(Long id) {
		// TODO Auto-generated method stub
		return voyageRepository.findById(id).get();
	}

	@Override
	public List<Voyage> getAllVoyages() {
		// TODO Auto-generated method stub
		return voyageRepository.findAll();
	}

	@Override
	public Page<Voyage> getAllVoyagesParPage(int page, int size) {
		return voyageRepository.findAll(PageRequest.of(page, size));	
	}

}
