package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.AnimalRequestDTO;
import com.yeferson.zoomascotas.dto.AnimalResponseDTO;

import java.util.List;

public interface AnimalService {

    AnimalResponseDTO saveAnimal(AnimalRequestDTO dto);
    List<AnimalResponseDTO> getAnimales();
    AnimalResponseDTO getAnimalById( Long id );
}
