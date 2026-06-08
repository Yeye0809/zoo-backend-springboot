package com.yeferson.zoomascotas.mapper;


import com.yeferson.zoomascotas.dto.AnimalResponseDTO;
import com.yeferson.zoomascotas.entity.Animal;

public class AnimalMapper {

    public static AnimalResponseDTO responseDTO(Animal animal){

        AnimalResponseDTO animaDto = new AnimalResponseDTO();

        animaDto.setIdAnimal(animal.getIdAnimal());
        animaDto.setNombre(animal.getNombre());
        animaDto.setGenero(animal.getGenero());
        animaDto.setEstado(animal.getEstado());
        animaDto.setTipo(animal.getTipo());

        if( animal.getCuidador() != null ){
            animaDto.setCuidadorId(animal.getCuidador().getCedula());
        }

        return animaDto;

    }

}
