package com.yeferson.zoomascotas.dto;


import java.time.LocalDate;
import java.util.List;

public class CuidadorDTO {

    private Long cedula;

    private Long telefono;

    private String nombre;

    private String apellido;

    private String genero;

    private String email;

    private LocalDate fNaci;

    private List<AnimalResponseDTO> animales;


    public CuidadorDTO(){}

    public CuidadorDTO(long cedula, long telefono, String nombre, String apellido, String genero, String email, LocalDate fNaci) {
        this.cedula = cedula;
        this.telefono = telefono;
        this.nombre = nombre;
        this.apellido = apellido;
        this.genero = genero;
        this.email = email;
        this.fNaci = fNaci;
    }

    public long getCedula() {
        return cedula;
    }

    public void setCedula(long cedula) {
        this.cedula = cedula;
    }

    public long getTelefono() {
        return telefono;
    }

    public void setTelefono(long telefono) {
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFNaci() {
        return fNaci;
    }

    public void setFNaci(LocalDate fNaci) {
        this.fNaci = fNaci;
    }

    public List<AnimalResponseDTO> getAnimales() {
        return animales;
    }

    public void setAnimales(List<AnimalResponseDTO> animales) {
        this.animales = animales;
    }
}
