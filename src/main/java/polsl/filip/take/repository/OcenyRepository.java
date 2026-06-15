package polsl.filip.take.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import polsl.filip.take.model.Oceny;

@Repository
public interface OcenyRepository extends JpaRepository<Oceny, Long> {
}