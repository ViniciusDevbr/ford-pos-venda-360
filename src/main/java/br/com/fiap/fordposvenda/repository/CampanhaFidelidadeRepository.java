package br.com.fiap.fordposvenda.repository;

import br.com.fiap.fordposvenda.model.CampanhaFidelidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampanhaFidelidadeRepository extends JpaRepository<CampanhaFidelidade, Long> {
}
