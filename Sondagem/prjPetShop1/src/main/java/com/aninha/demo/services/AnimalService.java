package com.aninha.demo.services;

import org.springframework.stereotype.Service;

public class AnimalService {
	@Service
	public class AnimalService {

		private final AnimalRepository animalRepository;

		public AnimalService(AnimalRepository jogorepository) {
			this.animalrepository = animalrepository;
		}

		public Jogo getAnimalByid(Long id) {
			return animalrepository.findById(id).orElse(null);
		}

		public List<Animal> getTodosAnimais() {
			return animalrepository.findAll();
		}

		public Animal salvarAnimal(Jogo jogo) {
			return animalrepository.save(jogo);
		}

		public void deleteAnimal(Long id) {
			animalrepository.deleteById(id);
		}

	}

}
