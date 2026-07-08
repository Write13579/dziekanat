package polsl.filip.take.model;

import java.time.LocalDateTime;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Prowadzacy")
@Data
public class Prowadzacy extends BaseEntity{

	@Column(name = "imie", length = 50)
	private String imie;
	
	@Column(name = "nazwisko", length = 80)
	private String nazwisko;

	@Column(name = "tytul_naukowy", length = 30)
	private String tytulNaukowy;
	
	@Column(name = "email", length = 120, unique = true)
	private String email;
	
	@Column(name = "telefon", length = 20)
	private String telefon;
	
	@Column(name = "katedra", length = 200)
	private String katedra;
	
	@OneToMany(mappedBy = "prowadzacy")
	@JsonIgnore
	private Set<PrzedmiotyProwadzacy> przedmiotyProwadzacy;

	@Column(name = "deleted_at")
	private LocalDateTime deletedAt;
}
