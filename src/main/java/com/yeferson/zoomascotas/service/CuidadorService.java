package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.CuidadorDTO;
import com.yeferson.zoomascotas.entity.Cuidador;


import java.util.List;


public interface CuidadorService {

    List<CuidadorDTO> getCuidadores();
    CuidadorDTO getCuidadorById(Long id);
    CuidadorDTO saveCuidador(CuidadorDTO cuDto);
    CuidadorDTO putCuidador(Long cedula, CuidadorDTO cuDto);

}
