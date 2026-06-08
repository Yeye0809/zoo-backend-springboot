package com.yeferson.zoomascotas.dto;


import java.time.LocalDate;

public class TransferenciaRequesDTO {


    private LocalDate fechaSalida;

    private Long idAnimal;

    private Long idZoologico;

    public TransferenciaRequesDTO(){}

    public TransferenciaRequesDTO(LocalDate fechaSalida, Long idAnimal, Long idZoologico) {
        this.fechaSalida = fechaSalida;
        this.idAnimal = idAnimal;
        this.idZoologico = idZoologico;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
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

}
