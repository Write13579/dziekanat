package polsl.filip.take.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import polsl.filip.take.model.Studenci;

import java.util.List;
import java.util.Optional;

// JpaRepository<TypEncji, TypKluczaGłównego>
public interface StudenciRepository extends JpaRepository<Studenci, Long> {

    // Dzięki tej jednej linijce Spring automatycznie stworzy metodę,
    // która wyszuka studenta po numerze albumu.
    Optional<Studenci> findByNrAlbumu(String nrAlbumu);
    
    Optional<Studenci> findByPesel(String pesel);
    
    Optional<Studenci> findByEmail(String email);
    
    List<Studenci> findByKierunek_Id(Long kierunekId);

}