package polsl.filip.take.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import polsl.filip.take.model.Prowadzacy;

import java.util.Optional;

// JpaRepository<TypEncji, TypKluczaGłównego>
public interface ProwadzacyRepository extends JpaRepository<Prowadzacy, Long> {

  Optional<Prowadzacy> findProwadzacyById(Long id);
  
  Optional<Prowadzacy> findByEmail(String email);


}