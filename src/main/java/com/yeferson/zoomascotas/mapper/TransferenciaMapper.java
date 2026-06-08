package com.yeferson.zoomascotas.mapper;
import com.yeferson.zoomascotas.dto.TransferenciaResponseDTO;
import com.yeferson.zoomascotas.entity.Transferencia;


public class TransferenciaMapper {


    public static TransferenciaResponseDTO toDto(Transferencia tr ){
        TransferenciaResponseDTO dto = new TransferenciaResponseDTO();

        dto.setId(tr.getId());
        dto.setFechaSalida(tr.getFechaSalida());
        dto.setIdAnimal(tr.getAnimal().getIdAnimal());
        dto.setIdZoologico(tr.getZoologico().getId());

        return dto;
    }


}
