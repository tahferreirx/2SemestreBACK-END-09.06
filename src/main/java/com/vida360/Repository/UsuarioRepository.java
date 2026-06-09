package com.vida360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vida360.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
	
	Usuario findByEmail(String email);

}
