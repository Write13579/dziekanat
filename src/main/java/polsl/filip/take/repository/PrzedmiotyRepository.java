package polsl.filip.take.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import polsl.filip.take.model.Przedmioty;

public interface PrzedmiotyRepository extends JpaRepository<Przedmioty, Long> {
	
	@Query("""
		    SELECT p FROM Przedmioty p
		    WHERE p.semestr = :semestr
		    AND p.kierunek.id = :kierunekId
		""")
		List<Przedmioty> findBySemestrAndKierunek(
		        @Param("semestr") int semestr,
		        @Param("kierunekId") Long kierunekId);
}