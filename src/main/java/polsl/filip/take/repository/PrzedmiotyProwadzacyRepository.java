package polsl.filip.take.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import polsl.filip.take.model.PrzedmiotyProwadzacy;

public interface PrzedmiotyProwadzacyRepository extends JpaRepository<PrzedmiotyProwadzacy, Long> {
	
	@Query("""
		    SELECT pp FROM PrzedmiotyProwadzacy pp
		    WHERE pp.prowadzacy.id = :prowadzacyId
		      AND pp.rokAkademicki = :rok
		""")
		List<PrzedmiotyProwadzacy> findByProwadzacyAndRok(
		        @Param("prowadzacyId") Long prowadzacyId,
		        @Param("rok") String rok);

	List<PrzedmiotyProwadzacy> findByProwadzacy_Id(Long prowadzacyId);
	List<PrzedmiotyProwadzacy> findByPrzedmioty_Id(Long przedmiotId);
}