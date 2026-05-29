package polsl.filip.take.model;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Oceny")
@Data
public class Oceny extends BaseEntity{
	
	@Column(name = "ocena")
	private double ocena;

	@Column(name = "data_wystawienia")
	private LocalDate dataWystawienia;
	
	@Column(name = "termin")
	private int termin;
	
	@Column(name = "rodzaj", length = 20)
	private String rodzaj;

	@Column(name = "uwagi")
	private String uwagi;
	
	@ManyToOne
	@JoinColumn(name = "student_id")
	private Studenci studenci;
	
	@ManyToOne
	@JoinColumn(name = "przedmiot_prowadzacy_id")
	private PrzedmiotyProwadzacy przedmiotyProwadzacy;
}