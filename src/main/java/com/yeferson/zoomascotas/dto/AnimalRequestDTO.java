package com.yeferson.zoomascotas.dto;

import com.yeferson.zoomascotas.entity.Cuidador;


public class AnimalRequestDTO {

    private String nombre;
    private String estado;
    private String genero;
    private String tipo;
    private Long cuidadorId ;

    public AnimalRequestDTO(){

    }

    public AnimalRequestDTO(Long cuidadorId, String estado, String genero, String nombre, String tipo) {
        this.cuidadorId = cuidadorId;
        this.estado = estado;
        this.genero = genero;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public Long getCuidadorId() {
        return cuidadorId;
    }

    public void setCuidadorId(Long cuidadorId) {
        this.cuidadorId = cuidadorId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


}
