package com.yeferson.zoomascotas.mapper;

import com.yeferson.zoomascotas.dto.AnimalResponseDTO;
import com.yeferson.zoomascotas.dto.CuidadorDTO;
import com.yeferson.zoomascotas.entity.Cuidador;

import java.util.List;

public class CuidadorMapper {

    public static CuidadorDTO toDto(Cuidador cuidador ){


        CuidadorDTO cuDto =  new CuidadorDTO();
        cuDto.setCedula(cuidador.getCedula());
        cuDto.setNombre(cuidador.getNombre());
        cuDto.setApellido(cuidador.getApellido());
        cuDto.setTelefono(cuidador.getTelefono());
        cuDto.setGenero( cuidador.getGenero());
        cuDto.setEmail(cuidador.getEmail());
        cuDto.setFNaci(cuidador.getFNaci());

        List<AnimalResponseDTO> animalesDto = cuidador.getAnimales().stream().map(a -> AnimalMapper.responseDTO(a)).toList();

        cuDto.setAnimales(animalesDto);

        return cuDto;
    }

    public static Cuidador toCuidador(CuidadorDTO cuDto){
        Cuidador cuidador = new Cuidador();

        cuidador.setCedula(cuDto.getCedula());
        cuidador.setNombre(cuDto.getNombre());
        cuidador.setApellido(cuDto.getApellido());
        cuidador.setEmail(cuDto.getEmail());
        cuidador.setGenero(cuDto.getGenero());
        cuidador.setTelefono(cuDto.getTelefono());
        cuidador.setFNaci(cuDto.getFNaci());

        return cuidador;
    }

}
