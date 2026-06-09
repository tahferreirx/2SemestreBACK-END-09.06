package com.vida360.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vida360.Entity.Aluno;
import com.vida360.Service.AlunoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AlunoController {

	private final AlunoService service;

	@PostMapping
	public Aluno cadastrar(@RequestBody Aluno aluno) {
		return service.cadastrar(aluno);
	}

	@GetMapping
	public List<Aluno> listar() {
		return service.listar();
	}

	@GetMapping("/{id}")
	public Aluno buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Aluno atualizar(
			@PathVariable Long id, 
			@RequestBody Aluno aluno) {
		return service.atualizar(id, aluno);
	}

	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Aluno deletado com sucesso";
	}

}
