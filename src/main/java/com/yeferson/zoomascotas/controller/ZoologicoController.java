package com.yeferson.zoomascotas.controller;

import com.yeferson.zoomascotas.dto.ZoologicoReponseDTO;
import com.yeferson.zoomascotas.dto.ZoologicoRequestDTO;
import com.yeferson.zoomascotas.service.ZoologicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zoologico")
public class ZoologicoController {

    ZoologicoService zoologicoService;

    public ZoologicoController( ZoologicoService zoologicoService ){
        this.zoologicoService = zoologicoService;
    }

    @PostMapping
    public ResponseEntity<ZoologicoReponseDTO> saveZoologico(@RequestBody ZoologicoRequestDTO dto ){
        return ResponseEntity.ok(zoologicoService.saveZoologico(dto));
    }

    @GetMapping
    public ResponseEntity<List<ZoologicoReponseDTO>> getZoologicos(){
        return ResponseEntity.ok(zoologicoService.getZoologicos());
    }

    @GetMapping("/{id}")
    public  ResponseEntity<ZoologicoReponseDTO> getZooById(@PathVariable Long id){
        return ResponseEntity.ok(zoologicoService.getZoologicoById(id));
    }

    @PutMapping("/{id}")
    public  ResponseEntity<ZoologicoReponseDTO> updateZoologico(@PathVariable Long id, @RequestBody ZoologicoRequestDTO dto){
        return ResponseEntity.ok(zoologicoService.updateZoologico(id, dto));
    }

}
