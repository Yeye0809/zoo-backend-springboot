package com.yeferson.zoomascotas.mapper;

import com.yeferson.zoomascotas.dto.ZoologicoReponseDTO;
import com.yeferson.zoomascotas.dto.ZoologicoRequestDTO;
import com.yeferson.zoomascotas.entity.Zoologico;

public class ZoologicoMapper {

    public static Zoologico toZoologico(ZoologicoRequestDTO dto ){
        Zoologico zoo = new Zoologico();
        zoo.setNombre(dto.getNombre());
        zoo.setCiudad(dto.getCiudad());
        zoo.setDireccion(dto.getDireccion());

        return zoo;
    }

    public static ZoologicoReponseDTO toDto( Zoologico zoo){
        ZoologicoReponseDTO dto = new ZoologicoReponseDTO();
        dto.setId(zoo.getId());
        dto.setNombre(zoo.getNombre());
        dto.setCiudad(zoo.getCiudad());
        dto.setDireccion(zoo.getDireccion());

        return dto;
    }

}
