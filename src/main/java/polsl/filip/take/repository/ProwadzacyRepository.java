package polsl.filip.take.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import polsl.filip.take.model.Prowadzacy;

import java.util.List;
import java.util.Optional;

// JpaRepository<TypEncji, TypKluczaGłównego>
public interface ProwadzacyRepository extends JpaRepository<Prowadzacy, Long> {

  Optional<Prowadzacy> findProwadzacyById(Long id);
  
  Optional<Prowadzacy> findByEmail(String email);

  List<Prowadzacy> findByDeletedAtIsNull();

  @Query("""
		    SELECT p FROM Prowadzacy p
		    WHERE p.katedra = :katedra
		    AND p.tytulNaukowy = :tytul
		    AND p.deletedAt IS NULL
		""")
		List<Prowadzacy> findByKatedraAndTytul(
		        @Param("katedra") String katedra,
		        @Param("tytul") String tytul);
}