package com.yeferson.zoomascotas.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cuidador")
public class Cuidador {

    @Id
    @Column(name = "cedula", nullable = false)
    private Long cedula;

    @Column(name = "telefono_cuidador", nullable = false)
    private Long telefono;

    @Column(name = "nombre_cuidador", nullable = false, length = 50 )
    private String nombre;

    @Column(name = "apellido_cuidador", nullable = false, length = 100)
    private String apellido;

    @Column(name = "genero_cuidador", nullable = false, length = 20)
    private String genero;

    @Column(name = "email_cuidador", length = 100)
    private String email;

    @Column(name = "fecha_nacimiento_cuidador", nullable = false)
    private LocalDate fNaci;

    @OneToMany( mappedBy = "cuidador")
    @JsonManagedReference
    List<Animal> animales = new ArrayList<>();


    public Cuidador(){}

    public Cuidador(long cedula, long telefono, String nombre, String apellido, String genero, String email, LocalDate fNaci) {
        this.cedula = cedula;
        this.telefono = telefono;
        this.nombre = nombre;
        this.apellido = apellido;
        this.genero = genero;
        this.email = email;
        this.fNaci = fNaci;
    }

    public void addAnimal(Animal animal){
        animales.add(animal);
        animal.setCuidador(this);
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

    public List<Animal> getAnimales() {
        return animales;
    }

    public void setAnimales(List<Animal> animales) {
        this.animales = animales;
    }

}
