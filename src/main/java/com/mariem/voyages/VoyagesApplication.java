package com.mariem.voyages;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.mariem.voyages.entities.Voyage;
import com.mariem.voyages.service.VoyageService;

@SpringBootApplication
public class VoyagesApplication implements CommandLineRunner {
	@Autowired
	VoyageService voyageService;

	public static void main(String[] args) {
		SpringApplication.run(VoyagesApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		voyageService.saveVoyage(new Voyage("Paris,France",3000.500,new Date(),new Date()));
		voyageService.saveVoyage(new Voyage("Rome,Italy",2000.500,new Date(),new Date()));
		voyageService.saveVoyage(new Voyage("Istanbul,Turkey",1000.500,new Date(),new Date()));
	}

}
