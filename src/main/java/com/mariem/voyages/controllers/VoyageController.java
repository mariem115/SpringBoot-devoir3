package com.mariem.voyages.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.mariem.voyages.entities.Voyage;
import com.mariem.voyages.service.VoyageService;

@Controller
public class VoyageController {
@Autowired
VoyageService voyageService;
 @RequestMapping("/ListeVoyages")
public String listeVoyages(ModelMap modelMap, @RequestParam (name="page",defaultValue = "0") int page, @RequestParam (name="size", defaultValue = "2") int size)
{
	 Page<Voyage> voys = voyageService.getAllVoyagesParPage(page, size);
	 modelMap.addAttribute("voyages", voys);
	 modelMap.addAttribute("pages", new int[voys.getTotalPages()]);
	 modelMap.addAttribute("currentPage", page);
	 modelMap.addAttribute("size", size);

	 return "listeVoyages";
}
 @RequestMapping("/showCreate")
public String showCreate()
{
return "createVoyage";
}
@RequestMapping("/saveVoyage")
public String saveVoyage(@ModelAttribute("voyaget") Voyage voyage,
@RequestParam("date") String date,
ModelMap modelMap) throws ParseException
{
//conversion de la date
 SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
 Date dateDepart = dateformat.parse(String.valueOf(date));
 voyage.setDateDepart(dateDepart);

 SimpleDateFormat dateformat2 = new SimpleDateFormat("yyyy-MM-dd");
 Date dateRetour = dateformat.parse(String.valueOf(date));
 voyage.setDateRetour(dateRetour);
 
 
 Voyage saveVoyage = voyageService.saveVoyage(voyage);
String msg ="Voyage enregistré avec Id "+saveVoyage.getIdVoyage();
modelMap.addAttribute("msg", msg);
return "createVoyage";
}


@RequestMapping("/supprimerVoyage")
public String supprimerVoyage(@RequestParam("id") Long id,
		ModelMap modelMap,
		@RequestParam (name="page",defaultValue = "0") int page,
		@RequestParam (name="size", defaultValue = "2") int size)
		
{
	voyageService.deleteVoyageById(id);
	Page<Voyage> voys = voyageService.getAllVoyagesParPage(page, size);
	modelMap.addAttribute("voyages", voys);
	modelMap.addAttribute("pages", new int[voys.getTotalPages()]);
	modelMap.addAttribute("currentPage", page);
	modelMap.addAttribute("size", size);
	return "listeVoyages";
}

@RequestMapping("/modifierVoyage")
public String editerVoyage(@RequestParam("id") Long id,
		ModelMap modelMap)
{
Voyage v= voyageService.getVoyage(id);
modelMap.addAttribute("Voyage", v);
return "editerVoyage";
}
@RequestMapping("/updateVoyage")
public String updateVoyage(@ModelAttribute("voyage") Voyage
voyage, @RequestParam("date") String date,
ModelMap modelMap) throws ParseException
{
//conversion de la date
SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
Date dateDepart = dateformat.parse(String.valueOf(date));
voyage.setDateDepart(dateDepart);

SimpleDateFormat dateformat2 = new SimpleDateFormat("yyyy-MM-dd");
Date dateRetour = dateformat.parse(String.valueOf(date));
voyage.setDateRetour(dateRetour);

voyageService.updateVoyage(voyage);
List<Voyage> voys = voyageService.getAllVoyages();
modelMap.addAttribute("produits", voys);
return "listeVoyages";
}
}