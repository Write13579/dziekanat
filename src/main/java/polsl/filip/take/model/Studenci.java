package polsl.filip.take.model;

import java.time.LocalDate;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "Studenci")
@Data
public class Studenci extends BaseEntity{

	@Column(name = "nr_albumu", length = 20, unique = true, nullable = false)
	private String nrAlbumu;
	
	@Column(name = "imie", length = 50)
	private String imie;
	
	@Column(name = "nazwisko", length = 80)
	private String nazwisko;

	@Column(name = "pesel", length = 11, unique = true)
	private String pesel;
	
	@Column(name = "email", length = 120, unique = true)
	private String email;
	
	@Column(name = "telefon", length = 20)
	private String telefon;
	
	@Column(name = "data_urodzenia", length = 200)
	private LocalDate dataUrodzenia;

	@Column(name = "adres", length = 50)
	private String adres;
	
	@Column(name = "rok_studiow")
	private int rokStudiow;
	
	@Column(name = "status", length = 30)
	private String status;
	
	@Column(name = "data_immatrykulacji")
	private LocalDate dataImmatrykulacji;
	
	@ManyToOne
	@JoinColumn(name = "kierunek_id")
	private Kierunek kierunek;
	
	@OneToMany(mappedBy = "studenci", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private Set<Oceny> oceny;
}

