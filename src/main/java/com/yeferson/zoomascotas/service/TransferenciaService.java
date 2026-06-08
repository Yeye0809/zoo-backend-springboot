package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.TransferenciaRequesDTO;
import com.yeferson.zoomascotas.dto.TransferenciaResponseDTO;

import java.util.List;

public interface TransferenciaService {

    TransferenciaResponseDTO saveTransferencia(TransferenciaRequesDTO tr);
    List<TransferenciaResponseDTO> getTransferencias();
    TransferenciaResponseDTO getTransferenciaById(Long id);
    TransferenciaResponseDTO updateTransferencia(Long id, TransferenciaRequesDTO dto);
}
