package com.aula7.gestaoalunos2026.services;

import com.aula7.gestaoalunos2026.model.Aluno;
import com.aula7.gestaoalunos2026.exceptions.*;
import com.aula7.gestaoalunos2026.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AlunoService {

@Autowired
private AlunoRepository repository;

public Aluno buscarPorId(String id) {
return repository.findById(Long.parseLong(id)).orElseThrow(() -> new ResorceNotFoundException("Aluno nao encontrado"));
}

public List<Aluno> buscarTodas() {
return repository.findAll();
}

public Aluno criar(Aluno aluno) {
return repository.save(aluno);
}

public Aluno atualizar(Aluno aluno) {
return repository.save(aluno);
}

public void deletar(String id) {
repository.deleteById(Long.parseLong(id));
}
}
