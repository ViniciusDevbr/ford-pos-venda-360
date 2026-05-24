package br.com.fiap.fordposvenda.repository;

import br.com.fiap.fordposvenda.model.Revisao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevisaoRepository extends JpaRepository<Revisao, Long> {
}
