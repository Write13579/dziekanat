package polsl.filip.take.model;

import java.time.LocalDateTime;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Przedmioty")
@Data
public class Przedmioty extends BaseEntity{

	@Column(name = "kod_przedmiotu", length = 20, unique = true)
	private String kodPrzedmiotu;
	
	@Column(name = "nazwa", length = 200)
	private String nazwa;
	
	@Column(name = "ects")
	private int ects;

	@Column(name = "forma", length = 30)
	private String forma;
	
	@Column(name = "liczba_godzin")
	private int liczbaGodzin;
	
	@Column(name = "semestr")
	private int semestr;
	
	@ManyToOne
	@JoinColumn(name = "kierunek_id")
	private Kierunek kierunek;
	
	@OneToMany(mappedBy = "przedmioty")
	@JsonIgnore
	private Set<PrzedmiotyProwadzacy> przedmiotyProwadzacy;

	@Column(name = "deleted_at")
	private LocalDateTime deletedAt;
}