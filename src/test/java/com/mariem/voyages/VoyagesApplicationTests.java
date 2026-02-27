package com.mariem.voyages;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.mariem.voyages.entities.Circuit;
import com.mariem.voyages.entities.Voyage;
import com.mariem.voyages.repos.VoyageRepository;
import com.mariem.voyages.service.VoyageService;

@SpringBootTest
class VoyagesApplicationTests {

	@Autowired
	private VoyageRepository voyageRepository;
	
	@Autowired
	private VoyageService voyageService;
	
	@Test
	public void testCreateVoyage() {
	Voyage voy = new Voyage("Paris,France",5000.0,new Date(),new Date());
	voyageRepository.save(voy);
	}
	
	@Test
	public void testFindVoyage()
	{
	Voyage v = voyageRepository.findById(1L).get(); 
	System.out.println(v);
	}
	
	@Test
	public void testUpdateVoyage()
	{
	Voyage v = voyageRepository.findById(1L).get();
	v.setPrix(1000.0);
	voyageRepository.save(v);
	System.out.println(v);
	}
	
	@Test
	public void testDeleteVoyage()
	{
		voyageRepository.deleteById(1L);
	}
	
	@Test
	public void testFindAllVoyages()
	{
		List<Voyage> voys = voyageRepository.findAll();
		for (Voyage v:voys)
			System.out.println(v);
	}
	
	@Test
	public void testFindByNomProduitContains()
	{
	Page<Voyage> voys = voyageService.getAllVoyagesParPage(0,2);
	System.out.println(voys.getSize());
	System.out.println(voys.getTotalElements());
	System.out.println(voys.getTotalPages());
	voys.getContent().forEach(p -> {System.out.println(p.toString());
	 });
	}
	
	@Test
	public void testFindVoyageByDestination()
	{
	List <Voyage> voys = voyageRepository.findByDestination("Istanbul,Turkey");
	for (Voyage v:voys)
		System.out.println(v);
	}
	@Test
	public void testFindVoyageByDestinationContains()
	{
	List <Voyage> voys = voyageRepository.findByDestinationContains("Fran");
	for (Voyage v:voys)
		System.out.println(v);
	}
	
	@Test
	public void testfindByNomPrix()
	{
	List<Voyage> voys = voyageRepository.findByDestinationPrix("Maldives,Indonesia", 4000.0);
	for (Voyage v : voys)
	{
	System.out.println(v);
	}
	}
	
	@Test
	public void testfindByCircuit()
	{
	Circuit cir = new Circuit();
	cir.setIdCir(1L);
	List<Voyage> voys = voyageRepository.findByCircuit(cir);
	for (Voyage v : voys)
	{
	System.out.println(v);
	}
	}
	
	@Test
	public void findByCircuitIdCir()
	{
	List<Voyage> voys = voyageRepository.findByCircuitIdCir(1L);
	for (Voyage v : voys)
	{
		System.out.println(v);
	}
	 }
	
	@Test
	public void testfindByOrderByDestinationAsc()
	{
	List<Voyage> voys =
	voyageRepository.findByOrderByDestinationAsc();
	for (Voyage v : voys)
	{
	System.out.println(v);
	}
	}
	
	@Test
	public void trierVoyagesDestinationsPrix()
	{
	List<Voyage> voys = voyageRepository.trierVoyagesDestinationsPrix();
	for (Voyage v : voys)
	{
		System.out.println(v);
	}
	}




}
