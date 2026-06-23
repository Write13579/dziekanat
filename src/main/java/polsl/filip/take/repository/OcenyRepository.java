package polsl.filip.take.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import polsl.filip.take.model.Oceny;

@Repository
public interface OcenyRepository extends JpaRepository<Oceny, Long> {

    List<Oceny> findByStudenciId(Long studentId);

    // 3x ndst z tego samego "przypisania przedmiot-prowadzacy"
    long countByStudenciIdAndPrzedmiotyProwadzacyIdAndOcenaLessThanEqual(
            Long studentId, Long ppId, double ocena);

    // Studenci, którzy nie zaliczyli danego przedmiotu u danego prowadzącego
    @Query("""
        SELECT DISTINCT o
        FROM Oceny o
        WHERE o.przedmiotyProwadzacy.id = :ppId
          AND o.ocena <= 2.0
    """)
    List<Oceny> findFailingOcenyByPrzedmiotyProwadzacyId(Long ppId);
}