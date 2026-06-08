package com.yeferson.zoomascotas.controller;

import com.yeferson.zoomascotas.dto.CuidadorDTO;
import com.yeferson.zoomascotas.entity.Cuidador;
import com.yeferson.zoomascotas.service.CuidadorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuidadores")
public class CuidadorController {


    CuidadorService cuidadorService;

    public CuidadorController( CuidadorService cuidadorService){
        this.cuidadorService = cuidadorService;
    }

    //Lista todos los cuidadores
    @GetMapping
    public ResponseEntity<List<CuidadorDTO>> getCuidadores(){
        List<CuidadorDTO> cuidadores = cuidadorService.getCuidadores();

        return ResponseEntity.ok(cuidadores);
    }

    //busca cuidador por ID
    @GetMapping("/{cedula}")
    public ResponseEntity<CuidadorDTO> getCuidadorById(@PathVariable Long cedula){
        CuidadorDTO cuidadorDTO =cuidadorService.getCuidadorById(cedula);
        return ResponseEntity.ok(cuidadorDTO);
    }

    //Guardar un nuevo cuidador
    @PostMapping
    public ResponseEntity<CuidadorDTO> saveCuidador(@RequestBody CuidadorDTO cuidador){
        CuidadorDTO cuidadorDTO = cuidadorService.saveCuidador(cuidador);
        return ResponseEntity.ok(cuidadorDTO);
    }

    //Actualizar cuidador
    @PutMapping("/{cedula}")
    public ResponseEntity<CuidadorDTO> updateCuidador(@PathVariable Long cedula, @RequestBody CuidadorDTO cuDto){
        CuidadorDTO cuidadorDTO = cuidadorService.putCuidador(cedula, cuDto);
        return ResponseEntity.ok(cuidadorDTO);
    }
}
