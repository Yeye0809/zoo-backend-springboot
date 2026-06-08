package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.ZoologicoReponseDTO;
import com.yeferson.zoomascotas.dto.ZoologicoRequestDTO;
import com.yeferson.zoomascotas.entity.Zoologico;
import com.yeferson.zoomascotas.mapper.ZoologicoMapper;
import com.yeferson.zoomascotas.repository.ZoologicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZoologicoServiceImpl implements ZoologicoService{

    ZoologicoRepository zoologicoRepository;

    public ZoologicoServiceImpl( ZoologicoRepository zoologicoRepository ){
        this.zoologicoRepository = zoologicoRepository;
    }

    @Override
    public ZoologicoReponseDTO saveZoologico(ZoologicoRequestDTO dto) {
        Zoologico zoo = ZoologicoMapper.toZoologico(dto);

        Zoologico  zooSave = zoologicoRepository.save(zoo);

        return ZoologicoMapper.toDto(zooSave);
    }

    @Override
    public List<ZoologicoReponseDTO> getZoologicos(){
        return zoologicoRepository.findAll().stream().map(ZoologicoMapper::toDto).toList();
    }

    @Override
    public ZoologicoReponseDTO getZoologicoById(Long id){
        Zoologico zoo = zoologicoRepository.findById(id).orElseThrow(()-> new RuntimeException("zoologico no encontrado"));
        return ZoologicoMapper.toDto(zoo);
    }

    @Override
    public ZoologicoReponseDTO updateZoologico(Long id, ZoologicoRequestDTO dto){
        Zoologico zoo = zoologicoRepository.findById(id).orElseThrow(()-> new RuntimeException("zoologico no existe"));

        zoo.setNombre(dto.getNombre());
        zoo.setCiudad(dto.getCiudad());
        zoo.setDireccion(dto.getDireccion());

       return ZoologicoMapper.toDto(zoologicoRepository.save(zoo));

    }


}
