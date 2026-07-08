package polsl.filip.take.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import polsl.filip.take.model.Oceny;

import org.springframework.data.repository.query.Param;

@Repository
public interface OcenyRepository extends JpaRepository<Oceny, Long> {

    List<Oceny> findByStudenciId(Long studentId);

    // 3x ndst z tego samego "przypisania przedmiot-prowadzacy"
    long countByStudenciIdAndPrzedmiotyProwadzacyIdAndOcenaLessThanEqual(
            Long studentId, Long ppId, double ocena);

    @Query("""
        SELECT COUNT(o) FROM Oceny o
        WHERE o.studenci.id = :studentId
        AND o.przedmiotyProwadzacy.id = :ppId
          AND o.ocena <= 2.0
    """)
        long countFailingGradesByStudentAndPrzedmiotProwadzacy(
            @Param("studentId") Long studentId,
          @Param("ppId") Long ppId);

    // Studenci, którzy nie zaliczyli danego przedmiotu u danego prowadzącego
    @Query("""
        SELECT DISTINCT o
        FROM Oceny o
        WHERE o.przedmiotyProwadzacy.id = :ppId
          AND o.ocena <= 2.0
    """)
    List<Oceny> findFailingOcenyByPrzedmiotyProwadzacyId(@Param("ppId") Long ppId);

    List<Oceny> findByPrzedmiotyProwadzacy_Id(Long ppId);
}