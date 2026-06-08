package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.CuidadorDTO;
import com.yeferson.zoomascotas.entity.Cuidador;
import com.yeferson.zoomascotas.mapper.CuidadorMapper;
import com.yeferson.zoomascotas.repository.CuidadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuidadorServiceImpl implements CuidadorService{


    CuidadorRepository cuidadorRepository;

    public CuidadorServiceImpl(CuidadorRepository cuidadorRepository){
        this.cuidadorRepository =  cuidadorRepository;
    }

    public List<CuidadorDTO> getCuidadores(){
        return cuidadorRepository.findAll()
                                 .stream()
                                 .map(CuidadorMapper::toDto)
                                .toList();
    }

    public CuidadorDTO getCuidadorById(Long id){

        Cuidador cuidador = cuidadorRepository.findById(id).orElseThrow(()-> new RuntimeException("Cuidador no encontrado"));

        CuidadorDTO cuDto = new CuidadorDTO();

        cuDto.setCedula(cuidador.getCedula());
        cuDto.setNombre(cuidador.getNombre());
        cuDto.setApellido(cuidador.getApellido());
        cuDto.setGenero(cuidador.getGenero());
        cuDto.setTelefono(cuidador.getTelefono());
        cuDto.setEmail(cuidador.getEmail());
        cuDto.setFNaci(cuidador.getFNaci());

        return cuDto;
    }

    public CuidadorDTO saveCuidador(CuidadorDTO cuDto){

        Cuidador cuidador = new Cuidador();

        cuidador.setCedula(cuDto.getCedula());
        cuidador.setNombre(cuDto.getNombre());
        cuidador.setApellido(cuDto.getApellido());
        cuidador.setEmail(cuDto.getEmail());
        cuidador.setGenero(cuDto.getGenero());
        cuidador.setTelefono(cuDto.getTelefono());
        cuidador.setFNaci(cuDto.getFNaci());

        Cuidador cuidadorSave = cuidadorRepository.save(cuidador);

        return CuidadorMapper.toDto(cuidadorSave);
    }

    public CuidadorDTO putCuidador(Long cedula, CuidadorDTO cuDto){
        Cuidador cuidador = cuidadorRepository.findById(cedula).orElseThrow(()-> new RuntimeException("Cuidador no encontrado"));

        cuidador.setCedula(cuDto.getCedula());
        cuidador.setNombre(cuDto.getNombre());
        cuidador.setApellido(cuDto.getApellido());
        cuidador.setEmail(cuDto.getEmail());
        cuidador.setGenero(cuDto.getGenero());
        cuidador.setTelefono(cuDto.getTelefono());
        cuidador.setFNaci(cuDto.getFNaci());

        Cuidador cuidadorUpdate = cuidadorRepository.save(cuidador);

        return CuidadorMapper.toDto(cuidadorUpdate);
    }
}
