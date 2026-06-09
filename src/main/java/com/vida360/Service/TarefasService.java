package com.vida360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vida360.Entity.Tarefas;
import com.vida360.Repository.TarefasRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TarefasService {
	
	private final TarefasRepository repository;

	public Tarefas cadastrar(Tarefas tarefas) {
		return repository.save(tarefas);
	}

	public List<Tarefas> listar() {
		return repository.findAll();
	}

	public Tarefas buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Tarefas não encontradas"));
	}

	public Tarefas atualizar (Long id, Tarefas tarefas) {
		Tarefas tarefasExistente = buscarPorId(id);
		
		tarefasExistente.setTitulo(tarefas.getTitulo());
		tarefasExistente.setDescricao(tarefas.getDescricao());
		tarefasExistente.setMateria(tarefas.getMateria());
		tarefasExistente.setDataEntrega(tarefas.getDataEntrega());
		tarefasExistente.setPrioridade(tarefas.getPrioridade());
		tarefasExistente.setStatus(tarefas.getStatus());
		
	
		return repository.save(tarefasExistente);
	}

	public void deletar(Long id) { 
		Tarefas tarefas = buscarPorId(id);
		
		repository.delete(tarefas);
	}
}
