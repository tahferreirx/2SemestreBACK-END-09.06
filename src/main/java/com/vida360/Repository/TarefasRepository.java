package com.vida360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vida360.Entity.Tarefas;

public interface TarefasRepository extends JpaRepository<Tarefas, Long>{

}
