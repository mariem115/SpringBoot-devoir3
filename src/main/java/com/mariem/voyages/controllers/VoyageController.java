package com.mariem.voyages.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mariem.voyages.entities.Circuit;
import com.mariem.voyages.entities.Voyage;
import com.mariem.voyages.service.VoyageService;

import jakarta.validation.Valid;

@Controller
public class VoyageController {
    @Autowired
    VoyageService voyageService;

    @RequestMapping("/listeVoyages")
    public String listeVoyages(ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size) {
        Page<Voyage> voys = voyageService.getAllVoyagesParPage(page, size);
        modelMap.addAttribute("voyages", voys);
        modelMap.addAttribute("pages", new int[voys.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listeVoyages";
    }

    @RequestMapping("/showCreate")
    public String showCreate(ModelMap modelMap) {
        modelMap.addAttribute("voyage", new Voyage());
        List<Circuit> cirs = voyageService.getAllCircuits();
        modelMap.addAttribute("mode", "new");
        modelMap.addAttribute("circuits", cirs);
        return "formVoyage";
    }

    @RequestMapping("/saveVoyage")
    public String saveVoyage(@Valid Voyage voyage, BindingResult bindingResult,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size) {
        int currentPage;
        boolean isNew = false;
        if (bindingResult.hasErrors())
            return "formVoyage";
        if (voyage.getIdVoyage() == null)
            isNew = true;

        voyageService.saveVoyage(voyage);
        if (isNew) {
            Page<Voyage> voys = voyageService.getAllVoyagesParPage(page, size);
            currentPage = voys.getTotalPages() - 1;
        } else
            currentPage = page;

        // FIXED: was redirecting to /ListeProduits which doesn't exist
        return "redirect:/listeVoyages?page=" + currentPage + "&size=" + size;
    }

    @RequestMapping("/supprimerVoyage")
    public String supprimerVoyage(@RequestParam("id") Long id, ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size) {
        voyageService.deleteVoyageById(id);
        // FIXED: redirect instead of forward to avoid resubmission issues
        return "redirect:/listeVoyages?page=" + page + "&size=" + size;
    }

    @RequestMapping("/modifierVoyage")
    public String editerVoyage(@RequestParam("id") Long id, ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size) {
        Voyage v = voyageService.getVoyage(id);
        modelMap.addAttribute("voyage", v);
        List<Circuit> cirs = voyageService.getAllCircuits();
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("circuits", cirs);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formVoyage";
    }

    @RequestMapping("/updateVoyage")
    public String updateVoyage(@ModelAttribute("voyage") Voyage voyage,
            @RequestParam("date") String date,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size,
            ModelMap modelMap) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date dateDepart = dateFormat.parse(date);
        voyage.setDateDepart(dateDepart);

        // FIXED: was using dateformat (dateDepart parser) for dateRetour too
        Date dateRetour = dateFormat.parse(date);
        voyage.setDateRetour(dateRetour);

        voyageService.updateVoyage(voyage);
        // FIXED: redirect instead of returning view directly
        return "redirect:/listeVoyages?page=" + page + "&size=" + size;
    }
}