package com.vida360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vida360.Entity.Metas;
import com.vida360.Repository.MetasRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetasService {
	
	private final MetasRepository repository;

	public Metas cadastrar(Metas metas) {
		return repository.save(metas);
	}

	public List<Metas> listar() {
		return repository.findAll();
	}

	public Metas buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Metas não encontradas"));
	}

	public Metas atualizar (Long id, Metas metas) {
		Metas metasExistente = buscarPorId(id);
		
		metasExistente.setTitulo(metas.getTitulo());
		metasExistente.setDescricao(metas.getDescricao());
		metasExistente.setCategoria(metas.getCategoria());
		metasExistente.setPrazo(metas.getPrazo());
		metasExistente.setProgresso(metas.getProgresso());
		metasExistente.setStatus(metas.getStatus());
		
	
		return repository.save(metasExistente);
	}

	public void deletar(Long id) { 
		Metas metas = buscarPorId(id);
		
		repository.delete(metas);
	}

}
