package com.aula7.gestaoalunos2026.repository;

import com.aula7.gestaoalunos2026.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
