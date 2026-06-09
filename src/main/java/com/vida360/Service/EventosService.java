package com.vida360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vida360.Entity.Eventos;
import com.vida360.Repository.EventosRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventosService {
	
	private final EventosRepository repository;

	public Eventos cadastrar(Eventos eventos) {
		return repository.save(eventos);
	}

	public List<Eventos> listar() {
		return repository.findAll();
	}

	public Eventos buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Evento não encontrado"));
	}

	public Eventos atualizar (Long id, Eventos eventos) {
		Eventos eventosExistente = buscarPorId(id);
		
		eventosExistente.setNome (eventos.getNome());
		eventosExistente.setDescricao(eventos.getDescricao());
		eventosExistente.setLocal(eventos.getLocal());
		eventosExistente.setData(eventos.getData());
		eventosExistente.setHorario(eventos.getHorario());
		eventosExistente.setTipo(eventos.getTipo());
	
		return repository.save(eventosExistente);
	}

	public void deletar(Long id) { 
		Eventos eventos = buscarPorId(id);
		
		repository.delete(eventos);
	}

}
