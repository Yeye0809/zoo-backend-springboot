package com.yeferson.zoomascotas.controller;


import com.yeferson.zoomascotas.dto.AnimalRequestDTO;
import com.yeferson.zoomascotas.dto.AnimalResponseDTO;
import com.yeferson.zoomascotas.service.AnimalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animal")
public class AnimalController {

    AnimalService animalService;

    public AnimalController( AnimalService animalService ){
        this.animalService = animalService;
    }

    @PostMapping
    public ResponseEntity<AnimalResponseDTO> saveAnimal(@RequestBody AnimalRequestDTO dto ){
        return ResponseEntity.ok( animalService.saveAnimal(dto) );
    }

    @GetMapping
    public ResponseEntity<List<AnimalResponseDTO>> getAnimales(){
        return ResponseEntity.ok(animalService.getAnimales());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalResponseDTO> getAnimaById(@PathVariable Long id ){
        return ResponseEntity.ok( animalService.getAnimalById(id));
    }

}
