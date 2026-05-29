package polsl.filip.take.model;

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
@Table(name = "PrzedmiotyProwadzacy")
@Data
public class PrzedmiotyProwadzacy extends BaseEntity{

	@Column(name = "rok_akademicki", length = 9)
	private String rokAkademicki;

	@Column(name = "semestr", length = 10)
	private String semestr;
	
	@ManyToOne
	@JoinColumn(name = "przedmiot_id")
	private Przedmioty przedmioty;
	
	@ManyToOne
	@JoinColumn(name = "prowadzacy_id")
	private Prowadzacy prowadzacy;
	
	@OneToMany(mappedBy = "przedmiotyProwadzacy")
	@JsonIgnore
	private Set<Oceny> oceny;
}
