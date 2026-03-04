package com.mariem.voyages.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mariem.voyages.entities.Circuit;

public interface CircuitRepository extends JpaRepository<Circuit, Long> {

}