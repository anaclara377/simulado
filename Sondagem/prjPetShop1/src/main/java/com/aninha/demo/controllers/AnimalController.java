
package com.aninha.demo.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.aninha.demo.entities.AnimalEntity;
import com.aninha.demo.services.AnimalServices;

@RestController
@RequestMapping("/animal")
public class AnimalController {

    private final AnimalServices animalServices;

    public AnimalController(AnimalServices animalServices) {
        this.animalServices = animalServices;
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalEntity> getAnimal(@PathVariable Long id) {

        AnimalEntity animalEntity = animalServices.getAnimalById(id);

        if (animalEntity != null) {
            return ResponseEntity.ok(animalEntity);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public List<AnimalEntity> getAllAnimals() {
        return animalServices.getTodosAnimais();
    }

    @PostMapping("/create")
    public AnimalEntity createAnimal(
            @RequestParam("nome") String nome,
            @RequestParam("tipo") String tipo,
            @RequestParam("raca") String raca,
            @RequestParam("idade") Double idade,
            @RequestParam("sexo") String sexo,
            @RequestParam("tutorNome") String tutorNome,
            @RequestParam("thumbnail") MultipartFile thumbnail
    ) throws IOException {

        byte[] imageBytes = thumbnail.getBytes();

        AnimalEntity animalEntity = new AnimalEntity();

        animalEntity.setNome(nome);
        animalEntity.setTipo(tipo);
        animalEntity.setRaca(raca);
        animalEntity.setIdade(idade);
        animalEntity.setSexo(sexo);
        animalEntity.setTutorNome(tutorNome);
        animalEntity.setThumbnail(imageBytes);

        return animalServices.salvarAnimalEntity(animalEntity);
    }
}
