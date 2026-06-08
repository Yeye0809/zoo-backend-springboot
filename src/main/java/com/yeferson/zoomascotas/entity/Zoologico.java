package com.yeferson.zoomascotas.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "zoologico")
public class Zoologico {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String ciudad;
    private String direccion;

    public  Zoologico(){

    }

    public Zoologico(String ciudad, String direccion, Long id, String nombre) {
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.id = id;
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {this.ciudad = ciudad;}

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
