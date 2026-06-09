package com.vida360.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Cursos {
	
	@Id
	@GeneratedValue(strategy =  GenerationType. IDENTITY)
	private Long id;
	
	private String nome;
	
	private String instituicao;
	
	private String cargaHoraria;
	
	private String area;
	
	private String nivel;
	
	private String status;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "aluno_id")
	private Aluno aluno;

}
