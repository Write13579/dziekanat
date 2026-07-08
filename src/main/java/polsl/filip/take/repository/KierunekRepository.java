package polsl.filip.take.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import polsl.filip.take.model.Kierunek;

public interface KierunekRepository extends JpaRepository<Kierunek, Long> {
    List<Kierunek> findByDeletedAtIsNull();
}