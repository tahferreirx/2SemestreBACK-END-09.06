package com.vida360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vida360.Entity.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long>{

}
