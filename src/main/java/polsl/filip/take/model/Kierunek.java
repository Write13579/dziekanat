package polsl.filip.take.model;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Kierunek")
@Data

public class Kierunek extends BaseEntity {
	
	@Column(name = "nazwa", length = 150)
	private String nazwa;
	
	@Column(name = "wydzial", length = 200)
	private String wydzial;

	@Column(name = "stopien", length = 20)
	private String stopien;

	@Column(name = "tryb", length = 150)
	private String tryb;

	@Column(name = "liczba_semestrow")
	private int liczbaSemestrow;
	
	@OneToMany(mappedBy = "kierunek")
	@JsonIgnore
	private Set<Studenci> studenci;
	@OneToMany(mappedBy = "kierunek")
	@JsonIgnore
	private Set<Przedmioty> przedmioty;
	
}
