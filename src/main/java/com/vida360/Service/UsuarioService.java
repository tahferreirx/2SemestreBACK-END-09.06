package com.vida360.Service;

import org.springframework.stereotype.Service;

import com.vida360.Entity.Usuario;
import com.vida360.Repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
	
	private final UsuarioRepository repository;
	
	private Usuario usuarioLogado;
	
	//cadastrar
	
	public String cadastrar(Usuario usuario) {
		Usuario usuarioExistente = repository.findByEmail(usuario.getEmail());
		
		if(usuarioExistente != null) {
			return "Email já cadastrado";
		}
		
		repository.save(usuario);
		
		return "Usuário cadastrado";
	}
	
	//login
	
	public String login(Usuario usuario) {
		
		Usuario usuarioBanco = repository.findByEmail(usuario.getEmail());
		
		if(usuarioBanco == null){
			return "Usuário não encontrado";
			
		}
		
		if(!usuarioBanco.getSenha().equals(usuario.getSenha())) {
			return "Senha incorreta";
		}
		
		usuarioLogado = usuarioBanco;
		
		return "Login realizado";
	}
	
	//logado
	
	public Usuario logado() {
		return usuarioLogado;
	}

}

