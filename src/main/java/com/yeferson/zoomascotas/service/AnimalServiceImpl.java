package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.AnimalRequestDTO;
import com.yeferson.zoomascotas.dto.AnimalResponseDTO;
import com.yeferson.zoomascotas.entity.Animal;
import com.yeferson.zoomascotas.entity.Cuidador;
import com.yeferson.zoomascotas.mapper.AnimalMapper;
import com.yeferson.zoomascotas.repository.AnimalRepository;
import com.yeferson.zoomascotas.repository.CuidadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalServiceImpl implements AnimalService {

    CuidadorRepository cuidadorRepository;
    AnimalRepository animalRepository;

    public AnimalServiceImpl ( CuidadorRepository cuidadorRepository, AnimalRepository animalRepository ){
        this.cuidadorRepository = cuidadorRepository;
        this.animalRepository = animalRepository;
    }

    public AnimalResponseDTO saveAnimal(AnimalRequestDTO dto){

        Cuidador cuidador = cuidadorRepository.findById(dto.getCuidadorId()).orElseThrow(()-> new RuntimeException("cuiador no encontrado"));

        Animal animal = new Animal();
        animal.setNombre(dto.getNombre());
        animal.setGenero(dto.getGenero());
        animal.setEstado(dto.getEstado());
        animal.setTipo(dto.getTipo());
        animal.setCuidador(cuidador);

        cuidador.addAnimal(animal);

        Animal animalSave =  animalRepository.save(animal);

        return AnimalMapper.responseDTO(animalSave);
    }

    public List<AnimalResponseDTO> getAnimales(){
        return animalRepository.findAll().stream().map(AnimalMapper::responseDTO).toList();
    }

    public AnimalResponseDTO getAnimalById( Long id ){
        Animal an = animalRepository.findById(id).orElseThrow(()-> new RuntimeException("Animal no encontrado"));

        return AnimalMapper.responseDTO(an);
    }
}
