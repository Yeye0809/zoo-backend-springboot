package com.yeferson.zoomascotas.service;

import com.yeferson.zoomascotas.dto.ZoologicoReponseDTO;
import com.yeferson.zoomascotas.dto.ZoologicoRequestDTO;


import java.util.List;

public interface ZoologicoService {

    ZoologicoReponseDTO saveZoologico(ZoologicoRequestDTO dto);
    List<ZoologicoReponseDTO> getZoologicos();
    ZoologicoReponseDTO getZoologicoById(Long id);
    ZoologicoReponseDTO updateZoologico(Long id, ZoologicoRequestDTO dto);


}
