package com.yeferson.zoomascotas.controller;

import com.yeferson.zoomascotas.dto.TransferenciaRequesDTO;
import com.yeferson.zoomascotas.dto.TransferenciaResponseDTO;
import com.yeferson.zoomascotas.service.TransferenciaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transferencia")
public class TransferenciaController {

    TransferenciaService transferenciaService;

    public TransferenciaController( TransferenciaService transferenciaService ){
        this.transferenciaService = transferenciaService;
    }

    @PostMapping
    public ResponseEntity<TransferenciaResponseDTO> saveTransferencia(@RequestBody TransferenciaRequesDTO dto){
        return ResponseEntity.ok(transferenciaService.saveTransferencia(dto));
    }
    @GetMapping
    public ResponseEntity<List<TransferenciaResponseDTO>> getTransferencias(){
        return ResponseEntity.ok(transferenciaService.getTransferencias());
    }
    @GetMapping("/{id}")
    public ResponseEntity<TransferenciaResponseDTO> getTransferenciaById(@PathVariable Long id){
        return  ResponseEntity.ok(transferenciaService.getTransferenciaById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TransferenciaResponseDTO> updateTransferencia(@PathVariable  Long id,@RequestBody TransferenciaRequesDTO dto){
        return ResponseEntity.ok(transferenciaService.updateTransferencia(id,dto));
    }
}
