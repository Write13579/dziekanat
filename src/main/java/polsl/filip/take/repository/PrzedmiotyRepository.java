package polsl.filip.take.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import polsl.filip.take.model.Przedmioty;

public interface PrzedmiotyRepository extends JpaRepository<Przedmioty, Long> {
}