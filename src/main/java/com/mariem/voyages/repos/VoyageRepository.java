package com.mariem.voyages.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mariem.voyages.entities.Voyage;

public interface VoyageRepository extends JpaRepository<Voyage, Long> {

}
