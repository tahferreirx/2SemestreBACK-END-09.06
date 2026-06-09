package com.vida360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vida360.Entity.Hobbies;
import com.vida360.Repository.HobbiesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HobbiesService {
	
	private final HobbiesRepository repository;

	public Hobbies cadastrar(Hobbies hobbies) {
		return repository.save(hobbies);
	}

	public List<Hobbies> listar() {
		return repository.findAll();
	}

	public Hobbies buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Hobbie não encontrado"));
	}

	public Hobbies atualizar (Long id, Hobbies hobbies) {
		Hobbies hobbiesExistente = buscarPorId(id);
		
		hobbiesExistente.setNome (hobbies.getNome());
		hobbiesExistente.setCategoria(hobbies.getCategoria());
		hobbiesExistente.setPlataforma(hobbies.getPlataforma());
		hobbiesExistente.setTempoSemanal(hobbies.getTempoSemanal());
		hobbiesExistente.setNivelHabilidade(hobbies.getNivelHabilidade());
		hobbiesExistente.setStatus(hobbies.getStatus());
	
		return repository.save(hobbiesExistente);
	}

	public void deletar(Long id) { 
		Hobbies hobbies = buscarPorId(id);
		
		repository.delete(hobbies);
	}

}
