package com.yeferson.zoomascotas.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "animal")
public class Animal {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long idAnimal;

    private String nombre;
    private String estado;
    private String genero;
    private String tipo;

    @ManyToOne
    @JoinColumn(name = "cuidador_id")
    @JsonBackReference
    Cuidador cuidador;

    public Animal(){

    }

    public Animal(String estado, String genero, Long idAnimal, String nombre, String tipo) {
        this.estado = estado;
        this.genero = genero;
        this.idAnimal = idAnimal;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public Cuidador getCuidador() {
        return cuidador;
    }

    public void setCuidador(Cuidador cuidador) {
        this.cuidador = cuidador;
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
