package br.com.fiap.fordposvenda.repository;

import br.com.fiap.fordposvenda.model.Concessionaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConcessionariaRepository extends JpaRepository<Concessionaria, Long> {
}
