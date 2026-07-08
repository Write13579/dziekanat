package polsl.filip.take.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import polsl.filip.take.model.Studenci;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// JpaRepository<TypEncji, TypKluczaGłównego>
public interface StudenciRepository extends JpaRepository<Studenci, Long> {

    // Dzięki tej jednej linijce Spring automatycznie stworzy metodę,
    // która wyszuka studenta po numerze albumu.
    Optional<Studenci> findByNrAlbumu(String nrAlbumu);
    
    Optional<Studenci> findByPesel(String pesel);
    
    Optional<Studenci> findByEmail(String email);
    
    List<Studenci> findByKierunek_Id(Long kierunekId);
    
    List<Studenci> findByStatus(String status);

    @Query("""
        SELECT DISTINCT s FROM Studenci s
        JOIN s.oceny o
        WHERE o.przedmiotyProwadzacy.id = :ppId AND o.ocena <= 2.0
    """)
    List<Studenci> findFailingByPrzedmiotProwadzacy(@Param("ppId") Long ppId);

    @Query("""
        SELECT DISTINCT s FROM Studenci s
        JOIN s.kierunek k
        JOIN k.przedmioty p
        JOIN p.przedmiotyProwadzacy pp
        WHERE pp.prowadzacy.id = :prowadzacyId
          AND p.deletedAt IS NULL
    """)
    List<Studenci> findStudentsByProwadzacy(@Param("prowadzacyId") Long prowadzacyId);

    List<Studenci> findByStatusIgnoreCase(String status);

}