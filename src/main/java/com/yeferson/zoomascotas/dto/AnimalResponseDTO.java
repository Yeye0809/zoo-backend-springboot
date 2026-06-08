package com.yeferson.zoomascotas.dto;

public class AnimalResponseDTO {

    private Long idAnimal;
    private String nombre;
    private String estado;
    private String genero;
    private String tipo;
    private Long cuidadorId ;

    public AnimalResponseDTO(){

    }

    public AnimalResponseDTO(Long cuidadorId, String estado, String tipo, String nombre, Long idAnimal, String genero) {
        this.cuidadorId = cuidadorId;
        this.estado = estado;
        this.tipo = tipo;
        this.nombre = nombre;
        this.idAnimal = idAnimal;
        this.genero = genero;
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

    public Long getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(Long idAnimal) {
        this.idAnimal = idAnimal;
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
