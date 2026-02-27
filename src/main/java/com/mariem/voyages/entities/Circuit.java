package com.mariem.voyages.entities;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Circuit {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idCir;
	private String nomCir;
	private String descriptionCir;
	@OneToMany (mappedBy ="circuit")
	private List<Voyage> voyages;
	
	public String getNomCir() {
		return nomCir;
	}
	public void setNomCir(String nomCir) {
		this.nomCir = nomCir;
	}
	public String getDescriptionCir() {
		return descriptionCir;
	}
	public void setDescriptionCir(String descriptionCir) {
		this.descriptionCir = descriptionCir;
	}
	public Circuit(String nomCir, String descriptionCir, List<Voyage> voyages) {
		super();
		this.nomCir = nomCir;
		this.descriptionCir = descriptionCir;
		this.voyages = voyages;
	}
	public Circuit() {
		super();
	}
	@Override
	public String toString() {
		return "Circuit [idCir=" + idCir + ", nomCir=" + nomCir + ", descriptionCir=" + descriptionCir + ", voyages="
				+ voyages + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(descriptionCir, idCir, nomCir, voyages);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Circuit other = (Circuit) obj;
		return Objects.equals(descriptionCir, other.descriptionCir) && Objects.equals(idCir, other.idCir)
				&& Objects.equals(nomCir, other.nomCir) && Objects.equals(voyages, other.voyages);
	}
	public void setIdCir(long l) {
		
	}
	
}
