package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.TransferenciaRequesDTO;
import com.yeferson.zoomascotas.dto.TransferenciaResponseDTO;
import com.yeferson.zoomascotas.entity.Animal;
import com.yeferson.zoomascotas.entity.Transferencia;
import com.yeferson.zoomascotas.entity.Zoologico;
import com.yeferson.zoomascotas.mapper.TransferenciaMapper;
import com.yeferson.zoomascotas.repository.AnimalRepository;
import com.yeferson.zoomascotas.repository.TransferenciaReposotiry;
import com.yeferson.zoomascotas.repository.ZoologicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferenciaServiceImpl implements TransferenciaService{

    AnimalRepository animalRepository;
    ZoologicoRepository zoologicoRepository;
    TransferenciaReposotiry transferenciaReposotiry;

    public TransferenciaServiceImpl( AnimalRepository animalRepository, ZoologicoRepository zoologicoRepository, TransferenciaReposotiry transferenciaReposotiry){
        this.animalRepository = animalRepository;
        this.zoologicoRepository = zoologicoRepository;
        this.transferenciaReposotiry = transferenciaReposotiry;
    }

    @Override
    public TransferenciaResponseDTO saveTransferencia(TransferenciaRequesDTO dto){

        Animal animal = animalRepository.findById(dto.getIdAnimal()).orElseThrow(()-> new RuntimeException("Animal no encontrado"));
        Zoologico zoologico = zoologicoRepository.findById(dto.getIdZoologico()).orElseThrow(()-> new RuntimeException("zoologico no encontrado"));

        Transferencia transferencia = new Transferencia();
        transferencia.setFechaSalida(dto.getFechaSalida());
        transferencia.setAnimal(animal);
        transferencia.setZoologico(zoologico);

        Transferencia transferenciaSave = transferenciaReposotiry.save(transferencia);

        return TransferenciaMapper.toDto(transferenciaSave);
    }

    @Override
    public List<TransferenciaResponseDTO> getTransferencias(){
        return transferenciaReposotiry.findAll().stream().map(TransferenciaMapper::toDto).toList();
    }

    @Override
    public TransferenciaResponseDTO getTransferenciaById(Long id){
        Transferencia tr = transferenciaReposotiry.findById(id).orElseThrow(()-> new RuntimeException("transferencia no encontrada"));

        return TransferenciaMapper.toDto(tr);
    }

    @Override
    public TransferenciaResponseDTO updateTransferencia(Long id, TransferenciaRequesDTO dto){
        Transferencia tr = transferenciaReposotiry.findById(id).orElseThrow(()->new  RuntimeException("Transferencia no encontrada"));
        Animal animal = animalRepository.findById(dto.getIdAnimal()).orElseThrow(()-> new RuntimeException("Animal no encontrado"));
        Zoologico zoologico = zoologicoRepository.findById(dto.getIdZoologico()).orElseThrow(()-> new RuntimeException("zoologico no encontrado"));

        tr.setAnimal(animal);
        tr.setZoologico(zoologico);
        tr.setFechaSalida(dto.getFechaSalida());


        Transferencia transferenciaUpdate = transferenciaReposotiry.save(tr);

        return TransferenciaMapper.toDto(transferenciaUpdate);
    }
}
