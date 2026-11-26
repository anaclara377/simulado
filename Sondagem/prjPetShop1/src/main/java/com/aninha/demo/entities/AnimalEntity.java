package com.aninha.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

public class AnimalEntity {

	@Entity
	@Table(name = "tb_petshop")
	public class PetShopEntity {
	 
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
	 
		private String nome;
	 
		private String tipo;
	 
		private String raça;
	 
		private Double idade;
	 
		private String sexo;
	 
		private String TutorNome;
		@Lob
		private byte[] thumbnail;
	 
		public PetShopEntity() {
	 
		}
	 
		public PetShopEntity(Long id, String nome, String tipo, String raça, Double idade, String sexo, String TutorNome,
				byte[] thumbnail) {
			super();
			this.id = id;
			this.nome = nome;
			this.tipo = tipo;
			this.raça = raça;
			this.idade = idade;
			this.sexo = sexo;
			this.TutorNome = TutorNome;
			this.thumbnail = thumbnail;
		}
	 
		public Long getId() {
			return id;
		}
	 
		public void setId(Long id) {
			this.id = id;
		}
	 
		public String getNome() {
			return nome;
		}
	 
		public void setNome(String nome) {
			this.nome = nome;
		}
	 
		public String getTipo() {
			return tipo;
		}
	 
		public void setTipo(String tipo) {
			this.tipo = tipo;
		}
	 
		public String getRaça() {
			return raça;
		}
	 
		public void setRaça(String raça) {
			this.raça = raça;
		}
	 
		public Double getIdade() {
			return idade;
		}
	 
		public void setIdade(Double idade) {
			this.idade = idade;
		}
	 
		public String getSexo() {
			return sexo;
		}
	 
		public void setSexo(String sexo) {
			this.sexo = sexo;
		}
	 
		public String getTutorNome() {
			return TutorNome;
		}
	 
		public void setTutorNome(String tutorNome) {
			TutorNome = tutorNome;
		}
	 
		public byte[] getThumbnail() {
			return thumbnail;
		}
	 
		public void setThumbnail(byte[] thumbnail) {
			this.thumbnail = thumbnail;
		}
	}
}	
	 