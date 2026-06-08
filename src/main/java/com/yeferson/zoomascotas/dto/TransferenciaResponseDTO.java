package com.yeferson.zoomascotas.dto;

import com.yeferson.zoomascotas.entity.Animal;
import com.yeferson.zoomascotas.entity.Zoologico;

import java.time.LocalDate;

public class TransferenciaResponseDTO {

    private Long id;

    private LocalDate fechaSalida;

    private Long idAnimal;

    private Long idZoologico;

    public TransferenciaResponseDTO(){}

    public TransferenciaResponseDTO(Long idAnimal, LocalDate fechaSalida, Long id, Long idZoologico) {
        this.idAnimal = idAnimal;
        this.fechaSalida = fechaSalida;
        this.id = id;
        this.idZoologico = idZoologico;
    }

    public Long getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(Long idAnimal) {
        this.idAnimal = idAnimal;
    }

    public Long getIdZoologico() {
        return idZoologico;
    }

    public void setIdZoologico(Long idZoologico) {
        this.idZoologico = idZoologico;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


}
