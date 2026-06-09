package com.vida360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vida360.Entity.Aluno;
import com.vida360.Repository.AlunoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlunoService {

	private final AlunoRepository repository;

	public Aluno cadastrar(Aluno aluno) {
		return repository.save(aluno);
	}

	public List<Aluno> listar() {
		return repository.findAll();
	}

	public Aluno buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
	}

	public Aluno atualizar (Long id, Aluno aluno) {
		Aluno alunoExistente = buscarPorId(id);
		
		alunoExistente.setEmail(aluno.getEmail());
		alunoExistente.setTelefone (aluno.getTelefone());
		alunoExistente.setTurma (aluno.getTurma());
		alunoExistente.setStatus(aluno.getStatus());
		alunoExistente.setPessoa(aluno.getPessoa());
	
		return repository.save(alunoExistente);
	}

	public void deletar(Long id) { 
		Aluno aluno = buscarPorId(id);
		
		repository.delete(aluno);
	}

}
