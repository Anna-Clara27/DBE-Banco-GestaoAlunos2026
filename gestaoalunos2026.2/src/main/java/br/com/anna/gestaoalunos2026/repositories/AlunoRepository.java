package br.com.anna.gestaoalunos2026.repositories;

import br.com.anna.gestaoalunos2026.model.Aluno;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno,Long>{

}